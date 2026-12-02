package com.rabtech.security.auth;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final AuthService service;
 public AuthController(AuthService service){this.service=service;}
 @PostMapping("/register") public Map<String,String> register(@Valid @RequestBody AuthRequest r){return Map.of("token",service.register(r));}
 @PostMapping("/login") public Map<String,String> login(@Valid @RequestBody AuthRequest r){return Map.of("token",service.login(r));}
}
