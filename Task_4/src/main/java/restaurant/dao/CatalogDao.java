package restaurant.dao;

import jakarta.persistence.EntityManagerFactory;

import java.math.BigDecimal;
import java.util.List;

public final class CatalogDao {
    private final EntityManagerFactory factory;
    private final RestaurantQueries queries;

    public CatalogDao(EntityManagerFactory factory, RestaurantQueries queries) {
        this.factory = factory;
        this.queries = queries;
    }

    public record MenuItem(int id, String name, BigDecimal price) {}
    public record Customer(int id, String name) {}

    public List<MenuItem> menu() {
        try (var manager = factory.createEntityManager()) {
            return queries.menu(manager).stream()
                    .map(item -> new MenuItem(item.id(), item.name(), item.price()))
                    .toList();
        }
    }

    public List<Customer> customers() {
        try (var manager = factory.createEntityManager()) {
            return queries.customers(manager).stream()
                    .map(customer -> new Customer(customer.id(), customer.name()))
                    .toList();
        }
    }
}
