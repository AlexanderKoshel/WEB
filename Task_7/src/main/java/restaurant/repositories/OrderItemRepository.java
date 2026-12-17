package restaurant.repositories;
import restaurant.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderItemRepository extends JpaRepository<OrderItem,OrderItemId> {

}
