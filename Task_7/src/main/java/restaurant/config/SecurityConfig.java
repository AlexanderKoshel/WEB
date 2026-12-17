package restaurant.config;
import org.springframework.beans.factory.annotation.Value;import org.springframework.context.annotation.*;import org.springframework.security.config.annotation.web.builders.HttpSecurity;import org.springframework.security.config.Customizer;import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.oauth2.jwt.*;import org.springframework.security.oauth2.core.*;import org.springframework.web.cors.*;import java.util.List;
@Configuration
public class SecurityConfig {
 @Bean @org.springframework.core.annotation.Order(1) SecurityFilterChain apiSecurity(HttpSecurity http)throws Exception{
  http.securityMatcher("/api/**").csrf(csrf->csrf.disable()).cors(Customizer.withDefaults()).sessionManagement(s->s.sessionCreationPolicy(org.springframework.security.config.http.SessionCreationPolicy.STATELESS)).authorizeHttpRequests(a->a.anyRequest().authenticated()).oauth2ResourceServer(o->o.jwt(Customizer.withDefaults()));return http.build();
 }
 @Bean @org.springframework.core.annotation.Order(2) SecurityFilterChain pages(HttpSecurity http)throws Exception{
  http.authorizeHttpRequests(a->a.requestMatchers("/home","/","/style.css","/error").permitAll().anyRequest().authenticated()).oauth2ResourceServer(o->o.jwt(Customizer.withDefaults()));return http.build();
 }
 @Bean CorsConfigurationSource corsConfigurationSource(){
  var c=new CorsConfiguration();c.setAllowedOrigins(List.of("http://localhost:4200"));c.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));c.setAllowedHeaders(List.of("Authorization","Content-Type"));
  var source=new UrlBasedCorsConfigurationSource();source.registerCorsConfiguration("/api/**",c);return source;
 }
 @Bean JwtDecoder jwtDecoder(@Value("${spring.security.oauth2.resourceserver.jwt.issuer-uri}") String issuer,@Value("${google.client-id}") String audience){
  var decoder=NimbusJwtDecoder.withJwkSetUri("https://www.googleapis.com/oauth2/v3/certs").build();
  var aud=new JwtClaimValidator<List<String>>("aud",v->v!=null&&v.contains(audience)&&!audience.isBlank());
  decoder.setJwtValidator(new DelegatingOAuth2TokenValidator<>(JwtValidators.createDefaultWithIssuer(issuer),aud));return decoder;
 }
}
