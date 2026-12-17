package restaurant.web.controller;
import restaurant.web.Command;import restaurant.auth.UserDao;
import jakarta.servlet.http.*;import org.thymeleaf.context.WebContext;import org.slf4j.*;
public record RegisterController(UserDao users) implements Command {
 public String execute(HttpServletRequest q,HttpServletResponse p,WebContext m)throws Exception{
  if(q.getMethod().equals("GET"))return "register";
  try{users.register(q.getParameter("login"),q.getParameter("password"));}
  catch(java.sql.SQLIntegrityConstraintViolationException e){m.setVariable("message","Логин занят");return "register";}
  LoggerFactory.getLogger(getClass()).info("User registered: {}",q.getParameter("login"));p.sendRedirect(q.getContextPath()+"/app/login");return null;
 }
}
