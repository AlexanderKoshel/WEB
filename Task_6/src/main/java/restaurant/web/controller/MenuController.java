package restaurant.web.controller;
import restaurant.web.Command;
import restaurant.dao.*;
import jakarta.servlet.http.*;
import org.thymeleaf.context.WebContext;
public class MenuController implements Command {
private final CatalogDao catalog;
public MenuController(CatalogDao catalog){this.catalog=catalog;}
public String execute(HttpServletRequest q,HttpServletResponse p,WebContext m) throws Exception {
m.setVariable("items",catalog.menu());return "menu";
}
}
