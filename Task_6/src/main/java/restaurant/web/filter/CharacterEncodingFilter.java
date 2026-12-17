package restaurant.web.filter;
import jakarta.servlet.*;import java.io.IOException;
public class CharacterEncodingFilter implements Filter {
 public void doFilter(ServletRequest q,ServletResponse p,FilterChain chain)throws IOException,ServletException{
  q.setCharacterEncoding("UTF-8");p.setCharacterEncoding("UTF-8");chain.doFilter(q,p);
 }
}
