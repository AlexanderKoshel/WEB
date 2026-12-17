package restaurant.repositories;
import restaurant.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RestaurantOrderRepository extends JpaRepository<RestaurantOrder,Long> {
org.springframework.data.domain.Page<RestaurantOrder> findByCustomer_Id(int customerId,org.springframework.data.domain.Pageable pageable);
 org.springframework.data.domain.Page<RestaurantOrder> findByConfirmedAtIsNotNull(org.springframework.data.domain.Pageable pageable);
 @org.springframework.data.jpa.repository.Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
 @org.springframework.data.jpa.repository.Query("select o from RestaurantOrder o where o.id=:id")
 java.util.Optional<RestaurantOrder> lockById(@org.springframework.data.repository.query.Param("id") long id);
}
