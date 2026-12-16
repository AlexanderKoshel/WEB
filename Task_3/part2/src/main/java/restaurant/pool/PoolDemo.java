package restaurant.pool;

import restaurant.db.ConnectionProvider;
import restaurant.db.ConnectionProvider.Lease;

import java.sql.SQLException;
import java.sql.SQLTransientConnectionException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

final class PoolDemo implements Runnable {
    private final ConnectionProvider connections;

    PoolDemo(ConnectionProvider connections) {
        this.connections = connections;
    }

    @Override
    public void run() {
        try {
            boolean timedOut;
            List<Long> ids;
            try (var first = connections.borrow();
                 var second = connections.borrow();
                 var third = connections.borrow();
                 var fourth = connections.borrow()) {
                ids = runParallel(List.of(first, second, third, fourth));
                System.out.println("4 параллельных запроса выполнены. ID соединений: " + ids);
                System.out.println("Все 4 соединения заняты. Запрашиваем пятое...");
                timedOut = checkTimeout();
            }

            try (var next = connections.borrow()) {
                long id = queryConnectionId(next, "SELECT CONNECTION_ID()");
                System.out.println("После возврата соединение снова доступно. ID: " + id);
                boolean passed = timedOut && ids.stream().distinct().count() == 4 && ids.contains(id);
                System.out.println(passed ? "Проверка пройдена." : "Проверка не пройдена.");
            }
        } catch (SQLException | ExecutionException failure) {
            Throwable cause = failure instanceof ExecutionException ? failure.getCause() : failure;
            System.out.println("Ошибка проверки пула: " + cause.getMessage());
        } catch (InterruptedException failure) {
            Thread.currentThread().interrupt();
            System.out.println("Проверка пула прервана.");
        }
    }

    private List<Long> runParallel(List<Lease> leases) throws InterruptedException, ExecutionException {
        var executor = Executors.newFixedThreadPool(leases.size());
        try {
            List<Callable<Long>> queries = leases.stream()
                    .<Callable<Long>>map(lease -> () -> queryConnectionId(lease, "SELECT CONNECTION_ID(), SLEEP(0.2)"))
                    .toList();
            var ids = new ArrayList<Long>();
            for (var result : executor.invokeAll(queries)) {
                ids.add(result.get());
            }
            return ids;
        } finally {
            executor.shutdownNow();
        }
    }

    private boolean checkTimeout() throws SQLException {
        long start = System.nanoTime();
        try (var fifth = connections.borrow()) {
            System.out.println("Пятое соединение выдано при заполненном пуле.");
            return false;
        } catch (SQLTransientConnectionException timeout) {
            long elapsedMillis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
            System.out.printf("Пятое соединение: тайм-аут (%d мс).%n", elapsedMillis);
            return true;
        }
    }

    private long queryConnectionId(Lease lease, String sql) throws SQLException {
        try (var statement = lease.connection().createStatement()) {
            statement.setQueryTimeout(5);
            try (var rows = statement.executeQuery(sql)) {
                if (!rows.next()) {
                    throw new SQLException("MySQL не вернул ID соединения.");
                }
                return rows.getLong(1);
            }
        }
    }
}
