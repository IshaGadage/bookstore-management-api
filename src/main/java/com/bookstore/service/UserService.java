package com.bookstore.service;

import com.bookstore.entity.User;
import com.bookstore.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

  private final UserRepository userRepository;
  private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public User register(String name, String email, String rawPassword, User.Role role) {
    if (userRepository.existsByEmail(email)) {
      throw new RuntimeException("Email already registered");
    }
    User user = User.builder()
        .name(name)
        .email(email)
        .password(encoder.encode(rawPassword))
        .role(role)
        .build();
    return userRepository.save(user);
  }

  public Optional<User> findByEmail(String email) {
    return userRepository.findByEmail(email);
  }

  public boolean matches(String raw, String encoded) {
    return encoder.matches(raw, encoded);
  }
}
