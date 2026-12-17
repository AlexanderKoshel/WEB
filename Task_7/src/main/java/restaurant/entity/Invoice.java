package restaurant.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")
@NamedQuery(name = Invoice.PAY, query = """
        UPDATE Invoice i SET i.paidAt = :now
        WHERE i.orderId = :orderId AND i.paidAt IS NULL
        """)
public class Invoice {
    public static final String PAY = "Invoice.pay";

    @Id
    @Column(name = "order_id")
    private Long orderId;

    @MapsId
    @OneToOne(optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private RestaurantOrder order;

    @Column(name = "issued_at", nullable = false)
    private LocalDateTime issuedAt;

    @Column(name = "paid_at")
    private LocalDateTime paidAt;

    protected Invoice() {}

    public Invoice(RestaurantOrder order, LocalDateTime issuedAt) {
        this.order = order;
        this.issuedAt = issuedAt;
    }

    public void pay(LocalDateTime now){paidAt=now;}
    public LocalDateTime issuedAt() {
        return issuedAt;
    }

    public LocalDateTime paidAt() {
        return paidAt;
    }
}
