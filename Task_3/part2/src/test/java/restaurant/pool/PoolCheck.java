package restaurant.pool;

import restaurant.db.ConnectionProvider;
import restaurant.db.DatabaseConfig;

import java.io.PrintStream;
import java.lang.reflect.Proxy;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.DriverPropertyInfo;
import java.sql.SQLException;
import java.sql.SQLTransientConnectionException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

public final class PoolCheck {
    private static final int THREADS = 4;
    private static final long WAIT_MILLIS = 3_000;
    private static final long TEST_TIMEOUT_SECONDS = 20;
    private static final DatabaseConfig TEST_DATABASE =
            new DatabaseConfig("jdbc:pool-check:errors", "", "");

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
        try {
            for (var handler : Logger.getLogger("").getHandlers()) {
                handler.setEncoding(StandardCharsets.UTF_8.name());
                handler.setLevel(Level.WARNING);
            }
            var database = DatabaseConfig.load();
            try (var custom = new MyConnectionPool(database, THREADS, WAIT_MILLIS)) {
                checkConcurrentQueries("MyConnectionPool", custom);
            }
            var hikari = new DataSource(database, THREADS, WAIT_MILLIS);
            try (hikari) {
                checkConcurrentQueries("HikariCP", hikari);
            }
            expect("HikariCP · запрос после закрытия пула", SQLException.class, hikari::borrow);

            checkCustomErrors();
            System.out.println("Итог: все проверки пройдены.");
        } catch (Exception | AssertionError failure) {
            var message = String.valueOf(failure.getMessage()).lines().findFirst().orElse("");
            System.err.printf("Сбой [%s] %s%n", failure.getClass().getSimpleName(), message);
            System.exit(1);
        }
    }

    private static void checkConcurrentQueries(String name, ConnectionProvider pool) throws Exception {
        var executor = Executors.newFixedThreadPool(THREADS);
        var ready = new CountDownLatch(THREADS);
        var release = new CountDownLatch(1);
        var queries = new ArrayList<Future<Long>>();
        try {
            for (int i = 0; i < THREADS; i++) {
                queries.add(executor.submit(() -> {
                    try (var lease = pool.borrow()) {
                        long connectionId = readConnectionId(lease);
                        ready.countDown();
                        await(release, "Поток не получил сигнал для возврата соединения.");
                        return connectionId;
                    }
                }));
            }
            awaitQueries(ready, queries);
            expect(name + " · пятый запрос дождался тайм-аута",
                    SQLTransientConnectionException.class, () -> {
                        try (var lease = pool.borrow()) {
                            throw new AssertionError("Пул выдал пятое соединение при лимите 4.");
                        }
                    });
            release.countDown();

            var ids = new HashSet<Long>();
            for (var query : queries) {
                ids.add(query.get(TEST_TIMEOUT_SECONDS, TimeUnit.SECONDS));
            }
            check(ids.size() == THREADS, name + " выдал одинаковые соединения разным потокам.");
            System.out.printf("OK %s · 4 потока, 4 успешных SQL-запроса, 4 разных соединения%n", name);
            try (var lease = pool.borrow()) {
                check(ids.contains(readConnectionId(lease)), name + " не переиспользовал соединение.");
            }
            System.out.printf("OK %s · возвращённое соединение использовано повторно%n", name);
        } finally {
            release.countDown();
            executor.shutdownNow();
        }
    }

    private static void awaitQueries(CountDownLatch ready, List<Future<Long>> queries)
            throws Exception {
        long deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(TEST_TIMEOUT_SECONDS);
        while (!ready.await(100, TimeUnit.MILLISECONDS)) {
            for (var query : queries) {
                if (query.isDone()) {
                    query.get();
                }
            }
            check(System.nanoTime() < deadline, "Четыре потока не получили соединения вовремя.");
        }
    }

    private static long readConnectionId(ConnectionProvider.Lease lease) throws SQLException {
        try (var query = lease.connection().prepareStatement("SELECT CONNECTION_ID()");
             var rows = query.executeQuery()) {
            check(rows.next(), "MySQL не вернула идентификатор соединения.");
            return rows.getLong(1);
        }
    }

    private static void checkCustomErrors() throws Exception {
        expect("MyConnectionPool · недопустимый размер пула", IllegalArgumentException.class,
                () -> new MyConnectionPool(TEST_DATABASE, 0, WAIT_MILLIS));
        expect("MyConnectionPool · недопустимое время ожидания", IllegalArgumentException.class,
                () -> new MyConnectionPool(TEST_DATABASE, 1, 0));

        var driver = new FaultDriver();
        DriverManager.registerDriver(driver);
        try {
            checkCustomState(driver);
            checkCustomCleanup(driver);
        } finally {
            DriverManager.deregisterDriver(driver);
        }
    }

    private static void checkCustomState(FaultDriver driver) throws Exception {
        driver.replies.add(() -> { throw new SQLException("Ошибка открытия для проверки."); });
        driver.replies.add(() -> { throw new IllegalStateException("Сбой драйвера для проверки."); });
        driver.replies.add(() -> fakeConnection("", null, true));

        var pool = new MyConnectionPool(TEST_DATABASE, 1, WAIT_MILLIS);
        try (pool) {
            expect("MyConnectionPool · JDBC-ошибка открытия, слот освобождён",
                    SQLException.class, pool::borrow);
            expect("MyConnectionPool · ошибка драйвера, слот освобождён",
                    IllegalStateException.class, pool::borrow);
            var lease = pool.borrow();
            try (lease) {
                Thread.currentThread().interrupt();
                try {
                    var error = expect("MyConnectionPool · ожидание прервано",
                            SQLTransientConnectionException.class, pool::borrow);
                    check(error.getCause() instanceof InterruptedException
                                    && Thread.currentThread().isInterrupted(),
                            "Пул потерял причину или флаг прерывания.");
                } finally {
                    Thread.interrupted();
                }
            }
            expect("MyConnectionPool · обращение к возвращённому соединению",
                    IllegalStateException.class, lease::connection);
        }
        expect("MyConnectionPool · запрос после закрытия пула", SQLException.class, pool::borrow);
    }

    private static void checkCustomCleanup(FaultDriver driver) throws SQLException {
        var logger = Logger.getLogger(MyConnectionPool.class.getName());
        var errors = new ArrayList<Throwable>();
        var recorder = new Handler() {
            @Override
            public void publish(LogRecord record) {
                errors.add(record.getThrown());
            }

            @Override
            public void flush() {}

            @Override
            public void close() {}
        };
        boolean logToConsole = logger.getUseParentHandlers();
        logger.setUseParentHandlers(false);
        logger.addHandler(recorder);
        try {
            checkReplacement(driver, errors, "isValid", "ошибка проверки соединения", true);
            checkReplacement(driver, errors, "rollback", "ошибка отката при возврате", true);
            checkReplacement(driver, errors, "close", "ошибка закрытия соединения", false);
        } finally {
            logger.removeHandler(recorder);
            logger.setUseParentHandlers(logToConsole);
        }
    }

    private static void checkReplacement(FaultDriver driver, List<Throwable> errors,
                                         String method, String scenario, boolean valid)
            throws SQLException {
        var fault = new SQLException(scenario);
        var faulty = fakeConnection(method, fault, valid);
        var replacement = fakeConnection("", null, true);
        driver.replies.add(() -> faulty);
        driver.replies.add(() -> replacement);
        try (var pool = new MyConnectionPool(TEST_DATABASE, 1, WAIT_MILLIS)) {
            try (var lease = pool.borrow()) {
                check(lease.connection() == faulty, "Не выдано тестовое соединение.");
            }
            try (var lease = pool.borrow()) {
                check(lease.connection() == replacement, "Неисправное соединение не заменено.");
            }
        }
        check(errors.remove(fault), "Пул не записал ошибку в журнал: " + scenario);
        System.out.printf("OK MyConnectionPool · %s [SQLException], соединение заменено%n", scenario);
    }

    private static Connection fakeConnection(String faultMethod, SQLException fault, boolean valid) {
        return (Connection) Proxy.newProxyInstance(PoolCheck.class.getClassLoader(),
                new Class<?>[]{Connection.class}, (proxy, method, args) -> {
                    String name = method.getName();
                    if (name.equals(faultMethod)) {
                        throw fault;
                    }
                    return switch (name) {
                        case "isValid" -> valid;
                        case "getAutoCommit" -> !faultMethod.equals("rollback");
                        case "isReadOnly" -> false;
                        case "clearWarnings", "close" -> null;
                        default -> throw new UnsupportedOperationException(name);
                    };
                });
    }

    private static <T extends Exception> T expect(String scenario, Class<T> type, CheckedAction action)
            throws Exception {
        try {
            action.run();
        } catch (Exception failure) {
            if (!type.isInstance(failure)) {
                throw failure;
            }
            System.out.printf("OK %s [%s]%n", scenario, failure.getClass().getSimpleName());
            return type.cast(failure);
        }
        throw new AssertionError("Исключение не получено: " + scenario);
    }

    private static void await(CountDownLatch latch, String message) throws InterruptedException {
        check(latch.await(TEST_TIMEOUT_SECONDS, TimeUnit.SECONDS), message);
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    @FunctionalInterface
    private interface CheckedAction {
        void run() throws Exception;
    }

    @FunctionalInterface
    private interface DriverReply {
        Connection open() throws SQLException;
    }

    // Подменяет JDBC только для сценариев отказа. Запросы с четырьмя потоками идут в MySQL.
    private static final class FaultDriver implements Driver {
        private final Queue<DriverReply> replies = new ArrayDeque<>();

        @Override
        public Connection connect(String url, Properties info) throws SQLException {
            if (!acceptsURL(url)) {
                return null;
            }
            var reply = replies.poll();
            check(reply != null, "Не задан ответ тестового драйвера.");
            return reply.open();
        }

        @Override
        public boolean acceptsURL(String url) {
            return TEST_DATABASE.url().equals(url);
        }

        @Override
        public DriverPropertyInfo[] getPropertyInfo(String url, Properties info) {
            return new DriverPropertyInfo[0];
        }

        @Override
        public int getMajorVersion() {
            return 1;
        }

        @Override
        public int getMinorVersion() {
            return 0;
        }

        @Override
        public boolean jdbcCompliant() {
            return false;
        }

        @Override
        public Logger getParentLogger() {
            return Logger.getLogger(FaultDriver.class.getName());
        }
    }
}
