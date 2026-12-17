package restaurant.config;
import org.springframework.context.annotation.*;import org.springframework.web.servlet.config.annotation.*;import org.springframework.web.servlet.i18n.*;import java.util.Locale;
@Configuration
public class LocaleConfig implements WebMvcConfigurer {
 @Bean public SessionLocaleResolver localeResolver(){var r=new SessionLocaleResolver();r.setDefaultLocale(Locale.forLanguageTag("ru"));return r;}
 @Bean public LocaleChangeInterceptor localeChangeInterceptor(){var i=new LocaleChangeInterceptor();i.setParamName("lang");return i;}
 @Override public void addInterceptors(InterceptorRegistry registry){registry.addInterceptor(localeChangeInterceptor());}
}
