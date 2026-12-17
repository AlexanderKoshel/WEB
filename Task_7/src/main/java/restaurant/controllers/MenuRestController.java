package restaurant.controllers;
import org.springframework.web.bind.annotation.*;import org.springframework.http.*;import org.springframework.dao.DataIntegrityViolationException;import restaurant.services.CatalogService;import java.math.BigDecimal;import java.util.List;
@RestController @RequestMapping("/api/menu") @CrossOrigin(origins="http://localhost:4200")
public class MenuRestController {
 private final CatalogService catalog;
 public MenuRestController(CatalogService catalog){this.catalog=catalog;}
 public record MenuInput(String description,BigDecimal price){}
 @GetMapping public List<CatalogService.MenuDto> all(){return catalog.apiMenu();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public CatalogService.MenuDto create(@RequestBody MenuInput input){return catalog.save(null,input.description(),input.price());}
 @PutMapping("/{id}") public CatalogService.MenuDto update(@PathVariable int id,@RequestBody MenuInput input){return catalog.save(id,input.description(),input.price());}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable int id){catalog.delete(id);}
 @ExceptionHandler(DataIntegrityViolationException.class) @ResponseStatus(HttpStatus.CONFLICT) public String conflict(){return "Dish is used in existing orders";}
}
