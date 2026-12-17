package restaurant.services;
import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
import restaurant.repositories.*;import restaurant.entity.*;import java.util.*;import java.time.LocalDateTime;import java.math.BigDecimal;
@Service
public class OrderService {
 private final RestaurantOrderRepository orders;private final CustomerRepository customers;private final MenuItemRepository menu;private final OrderItemRepository lines;private final InvoiceRepository invoices;
 public OrderService(RestaurantOrderRepository orders,CustomerRepository customers,MenuItemRepository menu,OrderItemRepository lines,InvoiceRepository invoices){this.orders=orders;this.customers=customers;this.menu=menu;this.lines=lines;this.invoices=invoices;}
 public record Line(String name,int quantity,BigDecimal price){}
 public record OrderView(long id,String customer,LocalDateTime created,boolean confirmed,boolean paid,List<Line> lines,BigDecimal total){}
 private OrderView view(RestaurantOrder o){
  var entries=o.items().stream().map(l->new Line(l.menuItem().name(),l.quantity(),l.unitPrice())).toList();
  var total=entries.stream().map(l->l.price().multiply(BigDecimal.valueOf(l.quantity()))).reduce(BigDecimal.ZERO,BigDecimal::add);
  return new OrderView(o.id(),o.customer().name(),o.createdAt(),o.confirmedAt()!=null,o.invoice()!=null&&o.invoice().paidAt()!=null,entries,total);
 }
 @Transactional(readOnly=true) public org.springframework.data.domain.Page<OrderView> history(int customer,org.springframework.data.domain.Pageable page){return orders.findByCustomer_Id(customer,page).map(this::view);}
 @Transactional(readOnly=true) public org.springframework.data.domain.Page<OrderView> confirmed(org.springframework.data.domain.Pageable page){return orders.findByConfirmedAtIsNotNull(page).map(this::view);}
 @Transactional public long place(int customer,Map<Integer,Integer> items){
  if(items.isEmpty()||items.values().stream().anyMatch(n->n<=0||n>1000))throw new IllegalArgumentException("Invalid quantities");
  var order=orders.saveAndFlush(new RestaurantOrder(customers.findById(customer).orElseThrow(),LocalDateTime.now()));
  items.forEach((id,qty)->lines.save(new OrderItem(order,menu.findById(id).orElseThrow(),qty)));
  return order.id();
 }
 @Transactional public boolean confirm(long id){
  var order=orders.lockById(id).orElseThrow();if(order.confirmedAt()!=null)return false;
  var now=LocalDateTime.now();order.confirm(now);invoices.save(new Invoice(order,now));return true;
 }
 @Transactional public boolean pay(long id){
  orders.lockById(id).orElseThrow();var invoice=invoices.findById(id).orElse(null);
  if(invoice==null||invoice.paidAt()!=null)return false;invoice.pay(LocalDateTime.now());return true;
 }
}
