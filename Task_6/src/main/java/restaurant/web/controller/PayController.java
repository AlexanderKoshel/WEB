package restaurant.web.controller;
import restaurant.web.Command;
import restaurant.dao.*;
import jakarta.servlet.http.*;
import org.thymeleaf.context.WebContext;
public class PayController implements Command {
private final OrderDao orders;
public PayController(OrderDao orders){this.orders=orders;}
public String execute(HttpServletRequest q,HttpServletResponse p,WebContext m) throws Exception {
m.setVariable("message",orders.pay(Long.parseLong(q.getParameter("id")))?"Счёт оплачен":"Нет неоплаченного счёта");return "result";
}
}
