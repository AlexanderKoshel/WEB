package restaurant;

import com.mysql.cj.jdbc.AbandonedConnectionCleanupThread;
import com.mysql.cj.jdbc.MysqlDataSource;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;
import restaurant.dao.CatalogDao;
import restaurant.dao.CriteriaRestaurantQueries;
import restaurant.dao.NamedRestaurantQueries;
import restaurant.dao.OrderDao;
import restaurant.dao.RestaurantQueries;
import restaurant.db.DatabaseConfig;

import java.io.IOException;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class JpaMain {
    private static final Logger LOG = Logger.getLogger(JpaMain.class.getName());

    private JpaMain() {}

    public static void main(String[] args) {
        var mode = args.length == 0 ? "criteria" : args[0];
        if (args.length > 1 || !Set.of("named", "criteria").contains(mode)) {
            System.err.println("Укажите режим named или criteria.");
            System.exit(2);
        }
        RestaurantQueries queries = mode.equals("named")
                ? new NamedRestaurantQueries() : new CriteriaRestaurantQueries();

        int exitCode = 0;
        try {
            var config = DatabaseConfig.load();
            var dataSource = new MysqlDataSource();
            dataSource.setURL(config.url());
            dataSource.setUser(config.user());
            dataSource.setPassword(config.password());
            var properties = Map.of("jakarta.persistence.nonJtaDataSource", dataSource);
            try (var factory = Persistence.createEntityManagerFactory("restaurant", properties)) {
                factory.getMetamodel();
                var catalog = new CatalogDao(factory, queries);
                var orders = new OrderDao(factory, queries);
                new RestaurantConsole(catalog, orders).run(mode);
            }
        } catch (IOException | PersistenceException failure) {
            LOG.log(Level.SEVERE, "Не удалось запустить приложение ресторана", failure);
            exitCode = 1;
        } finally {
            AbandonedConnectionCleanupThread.checkedShutdown();
        }
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }
}
