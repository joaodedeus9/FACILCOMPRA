package com.facilcompra.auth;

import org.springframework.beans.factory.annotation.Value;import org.springframework.boot.CommandLineRunner;import org.springframework.context.annotation.Bean;import org.springframework.context.annotation.Configuration;import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class AdminBootstrap {
 @Bean CommandLineRunner createConfiguredAdmin(AppUserRepository users,PasswordEncoder encoder,@Value("${app.admin.email:}") String email,@Value("${app.admin.password:}") String password){return args->{
  if(email!=null&&!email.isBlank()&&password!=null&&!password.isBlank()&&!users.existsByEmailIgnoreCase(email)){
   if(password.length()<12)throw new IllegalStateException("ADMIN_PASSWORD deve ter pelo menos 12 caracteres.");
   AppUser a=new AppUser();a.setName("Administrador FACILCOMPRA");a.setEmail(email.trim().toLowerCase());a.setPasswordHash(encoder.encode(password));a.setRole(Role.ADMIN);a.setSellerApproved(true);users.save(a);
  }
 };}
}
