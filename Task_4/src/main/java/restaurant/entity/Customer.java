package restaurant.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "customers")
@NamedQuery(name = Customer.LIST, query = "SELECT c FROM Customer c ORDER BY c.id")
public class Customer {
    public static final String LIST = "Customer.list";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 120)
    private String name;

    protected Customer() {}

    public int id() {
        return id;
    }

    public String name() {
        return name;
    }
}
