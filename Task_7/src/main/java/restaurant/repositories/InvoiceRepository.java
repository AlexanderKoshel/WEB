package restaurant.repositories;
import restaurant.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
public interface InvoiceRepository extends JpaRepository<Invoice,Long> {

}
