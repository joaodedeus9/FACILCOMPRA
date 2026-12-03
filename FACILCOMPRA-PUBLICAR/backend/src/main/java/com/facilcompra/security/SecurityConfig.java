package com.facilcompra.security;

import org.springframework.context.annotation.*;import org.springframework.http.HttpMethod;import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder passwordEncoder(){return new BCryptPasswordEncoder();}
 @Bean SecurityFilterChain filterChain(HttpSecurity http,JwtAuthFilter jwt)throws Exception{
  return http.csrf(c->c.disable()).cors(c->{}).sessionManagement(s->s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
   .authorizeHttpRequests(a->a.requestMatchers("/api/auth/**","/error").permitAll()
    .requestMatchers(HttpMethod.GET,"/api/products/**").permitAll()
    .requestMatchers(HttpMethod.POST,"/api/orders").hasAnyRole("CUSTOMER","ADMIN")
    .requestMatchers(HttpMethod.GET,"/api/orders").hasAnyRole("CUSTOMER","ADMIN")
    .requestMatchers(HttpMethod.GET,"/api/orders/**").hasAnyRole("CUSTOMER","ADMIN")
    .requestMatchers("/api/orders/**").hasRole("ADMIN")
    .requestMatchers(HttpMethod.POST,"/api/products").hasRole("ADMIN")
    .requestMatchers(HttpMethod.POST,"/api/products/**").hasRole("ADMIN")
    .requestMatchers(HttpMethod.PUT,"/api/products/**").hasRole("ADMIN")
    .requestMatchers(HttpMethod.DELETE,"/api/products/**").hasRole("ADMIN")
    .anyRequest().authenticated())
   .addFilterBefore(jwt,UsernamePasswordAuthenticationFilter.class).build();
 }
}
