package restaurant.repositories;
import restaurant.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MenuItemRepository extends JpaRepository<MenuItem,Integer> {

}
