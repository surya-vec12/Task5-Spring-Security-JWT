package com.rabtech.security.auth;
import com.rabtech.security.entity.AppUser;
import com.rabtech.security.repository.UserRepository;
import com.rabtech.security.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthService(UserRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
 public String register(AuthRequest r){
  if(users.existsByUsername(r.username()))throw new IllegalArgumentException("Username already exists");
  AppUser u=new AppUser();u.setUsername(r.username());u.setPassword(encoder.encode(r.password()));u.setRole("ROLE_USER");users.save(u);
  return jwt.generate(u.getUsername());
 }
 public String login(AuthRequest r){
  AppUser u=users.findByUsername(r.username()).orElseThrow(()->new IllegalArgumentException("Invalid credentials"));
  if(!encoder.matches(r.password(),u.getPassword()))throw new IllegalArgumentException("Invalid credentials");
  return jwt.generate(u.getUsername());
 }
}
