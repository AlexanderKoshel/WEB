package restaurant.services;
import org.springframework.stereotype.Service;import org.springframework.data.domain.*;import restaurant.repositories.*;import restaurant.entity.*;import java.util.List;
@Service
public class CatalogService {
 private final MenuItemRepository menu;private final CustomerRepository customers;
 public CatalogService(MenuItemRepository menu,CustomerRepository customers){this.menu=menu;this.customers=customers;}
 public List<MenuItem> menu(){return menu.findAll(Sort.by("id"));}
 public List<Customer> customers(){return customers.findAll(Sort.by("id"));}
}
