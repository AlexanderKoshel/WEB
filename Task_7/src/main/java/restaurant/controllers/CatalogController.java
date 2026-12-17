package restaurant.controllers;
import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import restaurant.services.CatalogService;
@Controller
public class CatalogController {
 private final CatalogService catalog;
 public CatalogController(CatalogService catalog){this.catalog=catalog;}
 @GetMapping({"/","/home"}) public String home(){return "home";}
 @GetMapping("/menu") public String menu(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="3") int size,Model m){var result=catalog.menu(paging(page,size));m.addAttribute("page",result);m.addAttribute("items",result.getContent());return "menu";}
 @GetMapping("/customers") public String customers(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="3") int size,Model m){var result=catalog.customers(paging(page,size));m.addAttribute("page",result);m.addAttribute("customers",result.getContent());return "customers";}
 private org.springframework.data.domain.Pageable paging(int page,int size){return org.springframework.data.domain.PageRequest.of(Math.max(0,page),Math.max(1,Math.min(100,size)),org.springframework.data.domain.Sort.by("name","id"));}
}
