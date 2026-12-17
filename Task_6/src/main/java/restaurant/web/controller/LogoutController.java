package restaurant.web.controller;
import restaurant.web.Command;import jakarta.servlet.http.*;import org.thymeleaf.context.WebContext;import org.slf4j.*;
public class LogoutController implements Command {
 public String execute(HttpServletRequest q,HttpServletResponse p,WebContext m)throws Exception{
  var s=q.getSession(false);if(s!=null)s.invalidate();LoggerFactory.getLogger(getClass()).info("Logout");p.sendRedirect(q.getContextPath()+"/app/login");return null;
 }
}
