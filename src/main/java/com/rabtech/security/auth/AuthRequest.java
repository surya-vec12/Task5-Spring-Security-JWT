package com.rabtech.security.auth;
import jakarta.validation.constraints.NotBlank;
public record AuthRequest(@NotBlank String username,@NotBlank String password){}
