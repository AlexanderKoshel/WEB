package restaurant.dao;

import jakarta.persistence.EntityManager;
import restaurant.entity.Customer;
import restaurant.entity.Invoice;
import restaurant.entity.MenuItem;
import restaurant.entity.RestaurantOrder;

import java.time.LocalDateTime;
import java.util.List;

public final class NamedRestaurantQueries implements RestaurantQueries {
    @Override
    public List<MenuItem> menu(EntityManager manager) {
        return manager.createNamedQuery(MenuItem.LIST, MenuItem.class).getResultList();
    }

    @Override
    public List<Customer> customers(EntityManager manager) {
        return manager.createNamedQuery(Customer.LIST, Customer.class).getResultList();
    }

    @Override
    public List<RestaurantOrder> customerOrders(EntityManager manager, int customerId) {
        return manager.createNamedQuery(RestaurantOrder.BY_CUSTOMER, RestaurantOrder.class)
                .setParameter("customerId", customerId)
                .getResultList();
    }

    @Override
    public List<RestaurantOrder> confirmedOrders(EntityManager manager) {
        return manager.createNamedQuery(RestaurantOrder.CONFIRMED, RestaurantOrder.class)
                .getResultList();
    }

    @Override
    public boolean confirm(EntityManager manager, long orderId, LocalDateTime now) {
        return manager.createNamedQuery(RestaurantOrder.CONFIRM)
                .setParameter("orderId", orderId)
                .setParameter("now", now)
                .executeUpdate() == 1;
    }

    @Override
    public boolean pay(EntityManager manager, long orderId, LocalDateTime now) {
        return manager.createNamedQuery(Invoice.PAY)
                .setParameter("orderId", orderId)
                .setParameter("now", now)
                .executeUpdate() == 1;
    }
}
