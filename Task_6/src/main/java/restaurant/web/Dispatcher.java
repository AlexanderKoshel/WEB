package restaurant.web;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.thymeleaf.*;
import org.thymeleaf.context.WebContext;
import org.thymeleaf.templateresolver.WebApplicationTemplateResolver;
import org.thymeleaf.web.servlet.JakartaServletWebApplication;
import restaurant.dao.*;
import restaurant.db.*;
import restaurant.web.controller.*;
import java.util.*;
import java.io.IOException;
import java.time.Instant;
import org.slf4j.*;

public class Dispatcher extends HttpServlet {
 private static final Logger LOG=LoggerFactory.getLogger(Dispatcher.class);
 private final Map<String,Command> commands=new HashMap<>();
 private TemplateEngine engine;
 private JakartaServletWebApplication application;
 @Override public void init() throws ServletException {
  try {
   application=JakartaServletWebApplication.buildApplication(getServletContext());
   var resolver=new WebApplicationTemplateResolver(application);
   resolver.setPrefix("/WEB-INF/templates/"); resolver.setSuffix(".html"); resolver.setCharacterEncoding("UTF-8"); resolver.setCacheable(false);
   engine=new TemplateEngine(); engine.setTemplateResolver(resolver);
   var connection=new JdbcConnector(DatabaseConfig.load());
   var catalog=new CatalogDao(connection); var orders=new OrderDao(connection);
   commands.put("GET /", (q,p,m)->"home");
   commands.put("GET /menu", new MenuController(catalog));
   commands.put("GET /customers", new CustomersController(catalog));
   commands.put("GET /orders", new OrdersController(catalog, orders));
   commands.put("GET /confirmed", new ConfirmedController(orders));
   commands.put("GET /place", new PlaceController(catalog,orders));
   commands.put("POST /place", new PlaceController(catalog,orders));
   commands.put("POST /confirm", new ConfirmController(orders));
   commands.put("POST /pay", new PayController(orders));
   var users=new restaurant.auth.UserDao(connection);
   commands.put("GET /register",new RegisterController(users));commands.put("POST /register",new RegisterController(users));
   commands.put("GET /login",new LoginController(users));commands.put("POST /login",new LoginController(users));
   commands.put("POST /logout",new LogoutController());
   commands.put("GET /403",(q,p,m)->{p.setStatus(403);return "403";});
   LOG.info("Restaurant started");
  } catch(Exception e){throw new ServletException(e);}
 }
 @Override protected void service(HttpServletRequest q,HttpServletResponse p) throws IOException {
  q.setCharacterEncoding("UTF-8"); p.setContentType("text/html;charset=UTF-8");
  var session=q.getSession(); String previous="Первый визит"; int visits=0;
  if(session.getAttribute("visits")==null){
   if(q.getCookies()!=null) for(var c:q.getCookies()){
    if(c.getName().equals("visits"))try{visits=Math.max(0,Math.min(1000000,Integer.parseInt(c.getValue())));}catch(NumberFormatException ignored){}
    if(c.getName().equals("lastVisit"))try{previous=Instant.parse(c.getValue()).toString();}catch(Exception ignored){}
   }
   session.setAttribute("visits",++visits); session.setAttribute("previous",previous);
   cookie(q,p,"visits",Integer.toString(visits));cookie(q,p,"lastVisit",Instant.now().toString());
  }
  var model=new WebContext(application.buildExchange(q,p));
  model.setVariable("user",session.getAttribute("user"));
  model.setVariable("visits",session.getAttribute("visits"));model.setVariable("previous",session.getAttribute("previous"));
  if(session.getAttribute("csrf")==null)session.setAttribute("csrf",java.util.UUID.randomUUID().toString());
  model.setVariable("csrf",session.getAttribute("csrf"));
  if(q.getMethod().equals("POST")&&!session.getAttribute("csrf").equals(q.getParameter("csrf"))){p.setStatus(403);engine.process("403",model,p.getWriter());return;}
  String path=q.getPathInfo()==null?"/":q.getPathInfo();
  LOG.info("{} {}",q.getMethod(),path);
  try{
   var command=commands.get(q.getMethod()+" "+path);
   if(command==null){p.setStatus(404);model.setVariable("message","Страница не найдена");engine.process("error",model,p.getWriter());return;}
   String view=command.execute(q,p,model);
   if(view!=null)engine.process(view,model,p.getWriter());
  }catch(IllegalArgumentException e){p.setStatus(400);model.setVariable("message","Проверьте введённые данные.");engine.process("error",model,p.getWriter());}
  catch(Exception e){LOG.error("Request failed",e);p.setStatus(500);model.setVariable("message","Не удалось выполнить операцию. Проверьте подключение к БД.");engine.process("error",model,p.getWriter());}
 }
 private void cookie(HttpServletRequest q,HttpServletResponse p,String name,String value){
  var c=new Cookie(name,value);c.setMaxAge(365*86400);c.setPath(q.getContextPath()+"/");c.setHttpOnly(true);c.setSecure(q.isSecure());p.addCookie(c);
 }
}
