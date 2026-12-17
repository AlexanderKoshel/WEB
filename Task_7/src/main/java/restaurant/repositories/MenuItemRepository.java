package restaurant.repositories;
import restaurant.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MenuItemRepository extends JpaRepository<MenuItem,Integer> {
 org.springframework.data.domain.Page<MenuItem> findAll(org.springframework.data.domain.Pageable pageable);

}
