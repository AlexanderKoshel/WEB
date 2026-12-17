package restaurant.repositories;
import restaurant.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantOrderRepository extends JpaRepository<RestaurantOrder,Long> {
java.util.List<RestaurantOrder> findByCustomer_IdOrderById(int customerId);
 java.util.List<RestaurantOrder> findByConfirmedAtIsNotNullOrderById();
 @org.springframework.data.jpa.repository.Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
 @org.springframework.data.jpa.repository.Query("select o from RestaurantOrder o where o.id=:id")
 java.util.Optional<RestaurantOrder> lockById(@org.springframework.data.repository.query.Param("id") long id);
}
