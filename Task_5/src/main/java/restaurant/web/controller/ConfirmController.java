package restaurant.web.controller;
import restaurant.web.Command;
import restaurant.dao.*;
import jakarta.servlet.http.*;
import org.thymeleaf.context.WebContext;
public class ConfirmController implements Command {
private final OrderDao orders;
public ConfirmController(OrderDao orders){this.orders=orders;}
public String execute(HttpServletRequest q,HttpServletResponse p,WebContext m) throws Exception {
m.setVariable("message",orders.confirm(Long.parseLong(q.getParameter("id")))?"Заказ подтверждён, счёт выставлен":"Заказ не найден или уже подтверждён");return "result";
}
}
