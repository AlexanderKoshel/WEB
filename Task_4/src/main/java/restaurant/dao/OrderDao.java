package restaurant.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import restaurant.entity.Customer;
import restaurant.entity.Invoice;
import restaurant.entity.MenuItem;
import restaurant.entity.OrderItem;
import restaurant.entity.RestaurantOrder;
import restaurant.model.Order;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public final class OrderDao {
    private final EntityManagerFactory factory;
    private final RestaurantQueries queries;

    public OrderDao(EntityManagerFactory factory, RestaurantQueries queries) {
        this.factory = factory;
        this.queries = queries;
    }

    public List<Order> customerOrders(int customerId) {
        try (var manager = factory.createEntityManager()) {
            return queries.customerOrders(manager, customerId).stream().map(this::toOrder).toList();
        }
    }

    public List<Order> confirmedOrders() {
        try (var manager = factory.createEntityManager()) {
            return queries.confirmedOrders(manager).stream().map(this::toOrder).toList();
        }
    }

    public long place(int customerId, Map<Integer, Integer> items) {
        if (items.isEmpty()) {
            throw new IllegalArgumentException("Добавьте хотя бы одно блюдо.");
        }
        return inTransaction(manager -> {
            var customer = manager.find(Customer.class, customerId);
            if (customer == null) {
                throw new IllegalArgumentException("Клиент №" + customerId + " не найден.");
            }
            var order = new RestaurantOrder(customer, now());
            manager.persist(order);
            manager.flush(); // The generated order ID is part of every line's primary key.

            for (var item : items.entrySet()) {
                var dish = manager.find(MenuItem.class, item.getKey());
                if (dish == null) {
                    throw new IllegalArgumentException("Блюдо №" + item.getKey() + " не найдено.");
                }
                if (item.getValue() <= 0) {
                    throw new IllegalArgumentException("Количество порций должно быть положительным.");
                }
                manager.persist(new OrderItem(order, dish, item.getValue()));
            }
            return order.id();
        });
    }

    public boolean confirm(long orderId) {
        return inTransaction(manager -> {
            var confirmedAt = now();
            if (!queries.confirm(manager, orderId, confirmedAt)) {
                return false;
            }
            var order = manager.getReference(RestaurantOrder.class, orderId);
            manager.persist(new Invoice(order, confirmedAt));
            return true;
        });
    }

    public boolean pay(long orderId) {
        return inTransaction(manager -> queries.pay(manager, orderId, now()));
    }

    private Order toOrder(RestaurantOrder order) {
        var lines = order.items().stream()
                .sorted(Comparator.comparingInt(item -> item.menuItem().id()))
                .map(item -> new Order.Line(item.menuItem().name(), item.quantity(), item.unitPrice()))
                .toList();
        var invoice = order.invoice();
        return new Order(order.id(), order.customer().name(), order.createdAt(), order.confirmedAt(),
                invoice == null ? null : invoice.issuedAt(), invoice == null ? null : invoice.paidAt(), lines);
    }

    private LocalDateTime now() {
        return LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS);
    }

    private <T> T inTransaction(Function<EntityManager, T> operation) {
        try (var manager = factory.createEntityManager()) {
            var transaction = manager.getTransaction();
            transaction.begin();
            try {
                T result = operation.apply(manager);
                transaction.commit();
                return result;
            } catch (RuntimeException failure) {
                try {
                    if (transaction.isActive()) {
                        transaction.rollback();
                    }
                } catch (RuntimeException rollbackFailure) {
                    failure.addSuppressed(rollbackFailure);
                }
                throw failure;
            }
        }
    }
}
