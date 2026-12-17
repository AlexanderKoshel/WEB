package restaurant.controllers;
import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import restaurant.services.*;import java.util.*;
@Controller
public class OrderController {
 private final CatalogService catalog;private final OrderService orders;
 public OrderController(CatalogService catalog,OrderService orders){this.catalog=catalog;this.orders=orders;}
 @GetMapping("/place") public String form(Model m){m.addAttribute("items",catalog.menu());m.addAttribute("customers",catalog.customers());return "place";}
 @PostMapping("/place") public String place(@RequestParam int customer,@RequestParam Map<String,String> params,Model m){
  var items=new LinkedHashMap<Integer,Integer>();
  params.forEach((key,value)->{if(key.startsWith("qty_")&&!value.isBlank()){int n=Integer.parseInt(value);if(n<0||n>1000)throw new IllegalArgumentException();if(n>0)items.put(Integer.parseInt(key.substring(4)),n);}});
  long id=orders.place(customer,items);return "redirect:/orders?customer="+customer;
 }
 @GetMapping("/orders") public String history(@RequestParam(required=false) Integer customer,Model m){m.addAttribute("customers",catalog.customers());m.addAttribute("orders",customer==null?List.of():orders.history(customer));return "orders";}
 @GetMapping("/confirmed") public String confirmed(Model m){m.addAttribute("orders",orders.confirmed());return "confirmed";}
 @PostMapping("/confirm") public String confirm(@RequestParam long id){orders.confirm(id);return "redirect:/confirmed";}
 @PostMapping("/pay") public String pay(@RequestParam long id){orders.pay(id);return "redirect:/confirmed";}
}
