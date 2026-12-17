package restaurant.repositories;
import restaurant.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface CustomerRepository extends JpaRepository<Customer,Integer> {
 org.springframework.data.domain.Page<Customer> findAll(org.springframework.data.domain.Pageable pageable);

}
