error id: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/security/SecurityConfig.java:_empty_/`<any>`#requestMatchers#permitAll#requestMatchers#permitAll#requestMatchers#permitAll#anyRequest#
file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/security/SecurityConfig.java
empty definition using pc, found symbol in pc: _empty_/`<any>`#requestMatchers#permitAll#requestMatchers#permitAll#requestMatchers#permitAll#anyRequest#
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1704
uri: file:///C:/Users/sange/Downloads/hostel_food_order_backend/src/main/java/com/hostel/foodorder/security/SecurityConfig.java
text:
```scala
package com.hostel.foodorder.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.*;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    @Autowired
    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html", "/swagger-ui/index.html").permitAll()
                .requestMatchers("/api/foods/**").permitAll()
                .anyReques@@t().authenticated()
            )
            .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
```


#### Short summary: 

empty definition using pc, found symbol in pc: _empty_/`<any>`#requestMatchers#permitAll#requestMatchers#permitAll#requestMatchers#permitAll#anyRequest#