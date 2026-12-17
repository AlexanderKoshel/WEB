package restaurant.services;
import org.springframework.stereotype.Service;import org.springframework.data.domain.*;import restaurant.repositories.*;import restaurant.entity.*;import java.util.List;
@Service
public class CatalogService {
 private final MenuItemRepository menu;private final CustomerRepository customers;
 public CatalogService(MenuItemRepository menu,CustomerRepository customers){this.menu=menu;this.customers=customers;}
 public record MenuDto(String id,String description,java.math.BigDecimal price){}
 private MenuDto dto(MenuItem item){return new MenuDto(Integer.toString(item.id()),item.name(),item.price());}
 public List<MenuDto> apiMenu(){return menu().stream().map(this::dto).toList();}
 private void validate(String description,java.math.BigDecimal price){
  if(description==null||description.isBlank()||description.length()>120||price==null||price.signum()<=0||price.scale()>2||price.compareTo(new java.math.BigDecimal("99999999.99"))>0)throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.BAD_REQUEST,"Invalid dish");
 }
 @org.springframework.transaction.annotation.Transactional public MenuDto save(Integer id,String description,java.math.BigDecimal price){
  validate(description,price);var item=id==null?new MenuItem(description.trim(),price):menu.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND));
  item.update(description.trim(),price);return dto(menu.saveAndFlush(item));
 }
 @org.springframework.transaction.annotation.Transactional public void delete(int id){
  if(!menu.existsById(id))throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.NOT_FOUND);
  menu.deleteById(id);menu.flush();
 }
 public Page<MenuItem> menu(Pageable page){return menu.findAll(page);}
 public Page<Customer> customers(Pageable page){return customers.findAll(page);}
 public List<MenuItem> menu(){return menu.findAll(Sort.by("id"));}
 public List<Customer> customers(){return customers.findAll(Sort.by("id"));}
}
