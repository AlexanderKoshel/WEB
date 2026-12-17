package restaurant.web;
import jakarta.servlet.http.*;
import org.thymeleaf.context.WebContext;
@FunctionalInterface
public interface Command {
 String execute(HttpServletRequest request, HttpServletResponse response, WebContext model) throws Exception;
}
