package restaurant.controllers;
import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import restaurant.services.CatalogService;
@Controller
public class CatalogController {
 private final CatalogService catalog;
 public CatalogController(CatalogService catalog){this.catalog=catalog;}
 @GetMapping({"/","/home"}) public String home(){return "home";}
 @GetMapping("/menu") public String menu(Model m){m.addAttribute("items",catalog.menu());return "menu";}
 @GetMapping("/customers") public String customers(Model m){m.addAttribute("customers",catalog.customers());return "customers";}
}
