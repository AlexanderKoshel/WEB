package restaurant.filters;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;import org.springframework.core.annotation.Order;
import jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException;
@Slf4j @Component @Order(1)
public class LoggingFilter implements Filter {
 public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain)throws IOException,ServletException{
  var q=(HttpServletRequest)request;try{chain.doFilter(request,response);}finally{log.info("{} {} status={}",q.getMethod(),q.getRequestURI(),((HttpServletResponse)response).getStatus());}
 }
}
