package com.bookstore.controller;

import com.bookstore.entity.User;
import com.bookstore.payload.JwtResponse;
import com.bookstore.payload.LoginRequest;
import com.bookstore.payload.RegisterRequest;
import com.bookstore.security.JwtUtil;
import com.bookstore.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

  private final UserService userService;
  private final JwtUtil jwtUtil;

  public AuthController(UserService userService, JwtUtil jwtUtil) {
    this.userService = userService;
    this.jwtUtil = jwtUtil;
  }

  @PostMapping("/register")
  public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest req) {
    User.Role role = User.Role.valueOf(req.getRole().toUpperCase());
    User u = userService.register(req.getName(), req.getEmail(), req.getPassword(), role);
    return ResponseEntity.ok(Map.of("id", u.getId(), "email", u.getEmail(), "role", u.getRole().name()));
  }

  @PostMapping("/login")
  public ResponseEntity<?> login(@Valid @RequestBody LoginRequest req) {
    User user = userService.findByEmail(req.getEmail())
        .orElseThrow(() -> new RuntimeException("Invalid credentials"));
    if (!userService.matches(req.getPassword(), user.getPassword())) {
      throw new RuntimeException("Invalid credentials");
    }
    String token = jwtUtil.generateToken(user.getEmail(), Map.of("role", user.getRole().name()));
    return ResponseEntity.ok(new JwtResponse(token));
  }
}
