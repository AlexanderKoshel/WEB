package restaurant.web.filter;
import jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException;import org.slf4j.*;import restaurant.auth.UserDao.User;
public class LoggingFilter implements Filter {
 public void doFilter(ServletRequest req,ServletResponse p,FilterChain chain)throws IOException,ServletException{
  var q=(HttpServletRequest)req;var s=q.getSession(false);var user=s==null?null:(User)s.getAttribute("user");
  LoggerFactory.getLogger(getClass()).info("{} {} {} ip={} user={}",java.time.Instant.now(),q.getMethod(),q.getRequestURI(),q.getRemoteAddr(),user==null?"anonymous":user.login());
  chain.doFilter(req,p);
 }
}
