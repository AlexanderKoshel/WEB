package restaurant.web.controller;
import restaurant.web.Command;import restaurant.auth.UserDao;
import jakarta.servlet.http.*;import org.thymeleaf.context.WebContext;import org.slf4j.*;
public record LoginController(UserDao users) implements Command {
 public String execute(HttpServletRequest q,HttpServletResponse p,WebContext m)throws Exception{
  if(q.getMethod().equals("GET"))return "login";
  var user=users.authenticate(q.getParameter("login"),q.getParameter("password"));
  if(user==null){LoggerFactory.getLogger(getClass()).warn("Login failed");m.setVariable("message","Неверный логин или пароль");p.setStatus(401);return "login";}
  q.changeSessionId();q.getSession().setAttribute("user",user);LoggerFactory.getLogger(getClass()).info("Login: {}",user.login());
  p.sendRedirect(q.getContextPath()+"/app/");return null;
 }
}
