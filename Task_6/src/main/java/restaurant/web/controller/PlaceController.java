package restaurant.web.controller;
import restaurant.web.Command;
import restaurant.dao.*;
import jakarta.servlet.http.*;
import org.thymeleaf.context.WebContext;
public class PlaceController implements Command {
private final CatalogDao catalog;
private final OrderDao orders;
public PlaceController(CatalogDao catalog, OrderDao orders){this.catalog=catalog;this.orders=orders;}
public String execute(HttpServletRequest q,HttpServletResponse p,WebContext m) throws Exception {
if(q.getMethod().equals("GET")){m.setVariable("items",catalog.menu());m.setVariable("customers",catalog.customers());return "place";}
 var items=new java.util.LinkedHashMap<Integer,Integer>();
 for(var item:catalog.menu()){String v=q.getParameter("qty_"+item.id());if(v!=null&&!v.isBlank()){int n=Integer.parseInt(v);if(n<0||n>1000)throw new IllegalArgumentException();if(n>0)items.put(item.id(),n);}}
 int customer=Integer.parseInt(q.getParameter("customer"));long id=orders.place(customer,items);
 m.setVariable("message","Заказ №"+id+" создан");return "result";
}
}
