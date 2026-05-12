package employee.managment.system.securityConfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.web.SecurityFilterChain;
//import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

//import com.drm.oauth2.security.JwtAuthenticationFilter;

//@Configuration
//@EnableWebSecurity
public class SecurityConfig {

//    @Autowired
//    private JwtAuthenticationFilter jwtAuthenticationFilter; // Inject your JWT filter
//
//    @Bean//(name = "customSecurityFilterChain") // Change here
//    public SecurityFilterChain mysecurityFilterChain(HttpSecurity httpSecurity) throws Exception {
//        httpSecurity.csrf(customizer -> customizer.disable()); // Disable CSRF for APIs
//
//        httpSecurity.authorizeHttpRequests(request -> {
//            request.requestMatchers("/login").permitAll() // Allow login without auth
//                   .requestMatchers("api/employees/getall", "/user").hasRole("admin") // Require admin role for these endpoints
//                   .anyRequest().authenticated(); // Require authentication for any other request
//        });
//
//        // Add JWT Authentication Filter
//        httpSecurity.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
//
//        return httpSecurity.build();
//    }
}
