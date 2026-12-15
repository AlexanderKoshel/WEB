package restaurant.dao;

import jakarta.persistence.EntityManager;
import restaurant.entity.Customer;
import restaurant.entity.Customer_;
import restaurant.entity.Invoice;
import restaurant.entity.Invoice_;
import restaurant.entity.MenuItem;
import restaurant.entity.MenuItem_;
import restaurant.entity.RestaurantOrder;
import restaurant.entity.RestaurantOrder_;

import java.time.LocalDateTime;
import java.util.List;

public final class CriteriaRestaurantQueries implements RestaurantQueries {
    @Override
    public List<MenuItem> menu(EntityManager manager) {
        var builder = manager.getCriteriaBuilder();
        var query = builder.createQuery(MenuItem.class);
        var item = query.from(MenuItem.class);
        query.select(item).orderBy(builder.asc(item.get(MenuItem_.id)));
        return manager.createQuery(query).getResultList();
    }

    @Override
    public List<Customer> customers(EntityManager manager) {
        var builder = manager.getCriteriaBuilder();
        var query = builder.createQuery(Customer.class);
        var customer = query.from(Customer.class);
        query.select(customer).orderBy(builder.asc(customer.get(Customer_.id)));
        return manager.createQuery(query).getResultList();
    }

    @Override
    public List<RestaurantOrder> customerOrders(EntityManager manager, int customerId) {
        var builder = manager.getCriteriaBuilder();
        var query = builder.createQuery(RestaurantOrder.class);
        var order = query.from(RestaurantOrder.class);
        query.select(order)
                .where(builder.equal(order.get(RestaurantOrder_.customer).get(Customer_.id), customerId),
                       builder.isNotEmpty(order.get(RestaurantOrder_.items)))
                .orderBy(builder.asc(order.get(RestaurantOrder_.id)));
        return manager.createQuery(query).getResultList();
    }

    @Override
    public List<RestaurantOrder> confirmedOrders(EntityManager manager) {
        var builder = manager.getCriteriaBuilder();
        var query = builder.createQuery(RestaurantOrder.class);
        var order = query.from(RestaurantOrder.class);
        query.select(order)
                .where(builder.isNotNull(order.get(RestaurantOrder_.confirmedAt)),
                       builder.isNotEmpty(order.get(RestaurantOrder_.items)))
                .orderBy(builder.asc(order.get(RestaurantOrder_.id)));
        return manager.createQuery(query).getResultList();
    }

    @Override
    public boolean confirm(EntityManager manager, long orderId, LocalDateTime now) {
        var builder = manager.getCriteriaBuilder();
        var update = builder.createCriteriaUpdate(RestaurantOrder.class);
        var order = update.from(RestaurantOrder.class);
        update.set(RestaurantOrder_.confirmedAt, now)
                .where(builder.equal(order.get(RestaurantOrder_.id), orderId),
                       builder.isNull(order.get(RestaurantOrder_.confirmedAt)));
        return manager.createQuery(update).executeUpdate() == 1;
    }

    @Override
    public boolean pay(EntityManager manager, long orderId, LocalDateTime now) {
        var builder = manager.getCriteriaBuilder();
        var update = builder.createCriteriaUpdate(Invoice.class);
        var invoice = update.from(Invoice.class);
        update.set(Invoice_.paidAt, now)
                .where(builder.equal(invoice.get(Invoice_.orderId), orderId),
                       builder.isNull(invoice.get(Invoice_.paidAt)));
        return manager.createQuery(update).executeUpdate() == 1;
    }
}
