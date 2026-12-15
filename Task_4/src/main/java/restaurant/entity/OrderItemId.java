package restaurant.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class OrderItemId implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name = "order_id")
    private long orderId;

    @Column(name = "menu_item_id")
    private int menuItemId;

    protected OrderItemId() {}

    public OrderItemId(long orderId, int menuItemId) {
        this.orderId = orderId;
        this.menuItemId = menuItemId;
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof OrderItemId id
                && orderId == id.orderId && menuItemId == id.menuItemId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, menuItemId);
    }
}
