package restaurant.web.controller;
import restaurant.web.Command;
import restaurant.dao.*;
import jakarta.servlet.http.*;
import org.thymeleaf.context.WebContext;
public class ConfirmedController implements Command {
private final OrderDao orders;
public ConfirmedController(OrderDao orders){this.orders=orders;}
public String execute(HttpServletRequest q,HttpServletResponse p,WebContext m) throws Exception {
m.setVariable("orders",orders.confirmedOrders());return "confirmed";
}
}
