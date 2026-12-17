package restaurant.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "menu_items")
@NamedQuery(name = MenuItem.LIST, query = "SELECT m FROM MenuItem m ORDER BY m.id")
public class MenuItem {
    public static final String LIST = "MenuItem.list";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    protected MenuItem() {}
    public MenuItem(String name,BigDecimal price){update(name,price);}
    public void update(String name,BigDecimal price){this.name=name;this.price=price;}

    public int id() {
        return id;
    }

    public String name() {
        return name;
    }

    public BigDecimal price() {
        return price;
    }
}
