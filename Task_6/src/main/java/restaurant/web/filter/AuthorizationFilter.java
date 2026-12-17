package restaurant.web.filter;
import jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException;import java.util.Set;import restaurant.auth.UserDao.User;import org.slf4j.*;
public class AuthorizationFilter implements Filter {
 private static final Set<String> ADMIN=Set.of("/customers","/confirmed","/confirm");
 private static final Set<String> USER=Set.of("/orders","/place","/pay");
 public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain)throws IOException,ServletException{
  var q=(HttpServletRequest)req;var p=(HttpServletResponse)res;var s=q.getSession(false);var user=s==null?null:(User)s.getAttribute("user");
  String role=user==null?"GUEST":user.role();String path=q.getPathInfo()==null?"/":q.getPathInfo();
  if((ADMIN.contains(path)&&!role.equals("ADMIN"))||(USER.contains(path)&&!Set.of("USER","ADMIN").contains(role))){
   LoggerFactory.getLogger(getClass()).warn("Forbidden: role={} path={}",role,path);p.sendRedirect(q.getContextPath()+"/app/403");return;}
  chain.doFilter(req,res);
 }
}
