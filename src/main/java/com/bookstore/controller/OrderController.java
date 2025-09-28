package com.bookstore.controller;

import com.bookstore.entity.Order;
import com.bookstore.entity.User;
import com.bookstore.payload.OrderRequest;
import com.bookstore.repository.UserRepository;
import com.bookstore.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

  private final OrderService orderService;
  private final UserRepository userRepository;

  public OrderController(OrderService orderService, UserRepository userRepository) {
    this.orderService = orderService;
    this.userRepository = userRepository;
  }

  @PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
  @PostMapping
  public ResponseEntity<Order> place(@Valid @RequestBody OrderRequest request, Authentication auth) {
    String email = (String) auth.getPrincipal();
    User user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
    Order order = orderService.placeOrder(user, request);
    return ResponseEntity.ok(order);
  }

  @PreAuthorize("hasRole('ADMIN')")
  @GetMapping
  public List<Order> all() {
    return orderService.all();
  }

  @PreAuthorize("hasAnyRole('CUSTOMER','ADMIN')")
  @GetMapping("/{id}")
  public Order get(@PathVariable Long id) {
    return orderService.get(id);
  }

  @PreAuthorize("hasRole('ADMIN')")
  @PutMapping("/{id}/status")
  public ResponseEntity<Order> updateStatus(@PathVariable Long id, @RequestParam Order.Status status) {
    return ResponseEntity.ok(orderService.updateStatus(id, status));
  }
}
