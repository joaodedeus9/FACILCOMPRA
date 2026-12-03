package com.facilcompra.auth;

import com.facilcompra.security.JwtService;
import jakarta.validation.Valid;import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;import org.springframework.security.crypto.password.PasswordEncoder;import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;import org.springframework.web.server.ResponseStatusException;

@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AppUserRepository users;private final PasswordEncoder encoder;private final JwtService jwt;
 public AuthController(AppUserRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
 @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED)
 public AuthResponse register(@Valid @RequestBody RegisterRequest req){
  if(users.existsByEmailIgnoreCase(req.email()))throw new ResponseStatusException(HttpStatus.CONFLICT,"E-mail já cadastrado.");
  AppUser u=new AppUser();u.setName(req.name().trim());u.setEmail(req.email().trim().toLowerCase());u.setPasswordHash(encoder.encode(req.password()));u.setRole(Role.CUSTOMER);u.setSellerApproved(false);users.save(u);return response(u);
 }
 @PostMapping("/register-seller") @ResponseStatus(HttpStatus.CREATED)
 public AuthResponse registerSeller(@Valid @RequestBody RegisterRequest req){
  if(users.existsByEmailIgnoreCase(req.email()))throw new ResponseStatusException(HttpStatus.CONFLICT,"E-mail já cadastrado.");
  AppUser u=new AppUser();u.setName(req.name().trim());u.setEmail(req.email().trim().toLowerCase());u.setPasswordHash(encoder.encode(req.password()));u.setRole(Role.SELLER);u.setSellerApproved(false);users.save(u);return response(u);
 }
 @GetMapping("/me") public UserView me(Authentication authentication){AppUser u=users.findByEmailIgnoreCase(authentication.getName()).orElseThrow();return new UserView(u.getId(),u.getName(),u.getEmail(),u.getRole().name(),u.isSellerApproved());}
 @PostMapping("/login") public AuthResponse login(@Valid @RequestBody LoginRequest req){
  AppUser u=users.findByEmailIgnoreCase(req.email()).filter(AppUser::isEnabled).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"E-mail ou senha inválidos."));
  if(!encoder.matches(req.password(),u.getPasswordHash()))throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"E-mail ou senha inválidos.");return response(u);
 }
 private AuthResponse response(AppUser u){return new AuthResponse(jwt.generate(u.getEmail(),u.getRole().name()),new UserView(u.getId(),u.getName(),u.getEmail(),u.getRole().name(),u.isSellerApproved()));}
 public record RegisterRequest(@NotBlank @Size(max=120) String name,@NotBlank @Email @Size(max=190) String email,@NotBlank @Size(min=8,max=72) String password){}
 public record LoginRequest(@NotBlank @Email String email,@NotBlank String password){}
 public record UserView(Long id,String name,String email,String role,boolean sellerApproved){}
 public record AuthResponse(String token,UserView user){}
}
