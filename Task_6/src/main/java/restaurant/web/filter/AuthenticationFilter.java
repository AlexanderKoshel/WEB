package restaurant.web.filter;
import jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException;import java.util.Set;
public class AuthenticationFilter implements Filter {
 static final Set<String> PUBLIC=Set.of("/","/login","/register","/menu","/403");
 public void doFilter(ServletRequest req,ServletResponse res,FilterChain chain)throws IOException,ServletException{
  var q=(HttpServletRequest)req;var p=(HttpServletResponse)res;var s=q.getSession(false);
  String path=q.getPathInfo()==null?"/":q.getPathInfo();
  if(!PUBLIC.contains(path)&&(s==null||s.getAttribute("user")==null)){p.sendRedirect(q.getContextPath()+"/app/login");return;}
  chain.doFilter(req,res);
 }
}
