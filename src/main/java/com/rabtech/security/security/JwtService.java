package com.rabtech.security.security;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.util.Date;
@Service
public class JwtService {
 private final SecretKey key;
 public JwtService(){
  String secret=System.getenv("JWT_SECRET");
  if(secret==null||secret.isBlank()) throw new IllegalStateException("Set JWT_SECRET environment variable (Base64, at least 32 bytes)");
  key=Keys.hmacShaKeyFor(java.util.Base64.getDecoder().decode(secret));
 }
 public String generate(String username){
  long now=System.currentTimeMillis();
  return Jwts.builder().subject(username).issuedAt(new Date(now)).expiration(new Date(now+86400000))
   .signWith(key).compact();
 }
 public String username(String token){
  return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();
 }
}
