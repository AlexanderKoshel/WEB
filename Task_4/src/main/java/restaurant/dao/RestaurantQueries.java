package restaurant.dao;

import jakarta.persistence.EntityManager;
import restaurant.entity.Customer;
import restaurant.entity.MenuItem;
import restaurant.entity.RestaurantOrder;

import java.time.LocalDateTime;
import java.util.List;

public interface RestaurantQueries {
    List<MenuItem> menu(EntityManager manager);
    List<Customer> customers(EntityManager manager);
    List<RestaurantOrder> customerOrders(EntityManager manager, int customerId);
    List<RestaurantOrder> confirmedOrders(EntityManager manager);
    boolean confirm(EntityManager manager, long orderId, LocalDateTime now);
    boolean pay(EntityManager manager, long orderId, LocalDateTime now);
}
