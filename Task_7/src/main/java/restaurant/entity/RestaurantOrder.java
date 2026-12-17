package restaurant.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "restaurant_orders")
@NamedQueries({
    @NamedQuery(name = RestaurantOrder.BY_CUSTOMER, query = """
            SELECT o FROM RestaurantOrder o
            WHERE o.customer.id = :customerId AND o.items IS NOT EMPTY ORDER BY o.id
            """),
    @NamedQuery(name = RestaurantOrder.CONFIRMED, query = """
            SELECT o FROM RestaurantOrder o
            WHERE o.confirmedAt IS NOT NULL AND o.items IS NOT EMPTY ORDER BY o.id
            """),
    @NamedQuery(name = RestaurantOrder.CONFIRM, query = """
            UPDATE RestaurantOrder o SET o.confirmedAt = :now
            WHERE o.id = :orderId AND o.confirmedAt IS NULL
            """)
})
public class RestaurantOrder {
    public static final String BY_CUSTOMER = "RestaurantOrder.byCustomer";
    public static final String CONFIRMED = "RestaurantOrder.confirmed";
    public static final String CONFIRM = "RestaurantOrder.confirm";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "confirmed_at")
    private LocalDateTime confirmedAt;

    @OneToMany(mappedBy = "order")
    private List<OrderItem> items = new ArrayList<>();

    @OneToOne(mappedBy = "order")
    private Invoice invoice;

    protected RestaurantOrder() {}

    public RestaurantOrder(Customer customer, LocalDateTime createdAt) {
        this.customer = customer;
        this.createdAt = createdAt;
    }

    public void confirm(LocalDateTime now){confirmedAt=now;}
    public Long id() {
        return id;
    }

    public Customer customer() {
        return customer;
    }

    public LocalDateTime createdAt() {
        return createdAt;
    }

    public LocalDateTime confirmedAt() {
        return confirmedAt;
    }

    public List<OrderItem> items() {
        return items;
    }

    public Invoice invoice() {
        return invoice;
    }
}
