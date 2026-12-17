package restaurant.web.controller;
import restaurant.web.Command;
import restaurant.dao.*;
import jakarta.servlet.http.*;
import org.thymeleaf.context.WebContext;
public class OrdersController implements Command {
private final CatalogDao catalog;
private final OrderDao orders;
public OrdersController(CatalogDao catalog, OrderDao orders){this.catalog=catalog;this.orders=orders;}
public String execute(HttpServletRequest q,HttpServletResponse p,WebContext m) throws Exception {
m.setVariable("customers",catalog.customers());if(q.getParameter("customer")!=null)m.setVariable("orders",orders.customerOrders(Integer.parseInt(q.getParameter("customer"))));return "orders";
}
}
