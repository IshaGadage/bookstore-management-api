package com.bookstore.service;

import com.bookstore.entity.*;
import com.bookstore.payload.OrderRequest;
import com.bookstore.repository.OrderItemRepository;
import com.bookstore.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

  private final OrderRepository orderRepository;
  private final OrderItemRepository orderItemRepository;
  private final BookService bookService;

  public OrderService(OrderRepository orderRepository,
                      OrderItemRepository orderItemRepository,
                      BookService bookService) {
    this.orderRepository = orderRepository;
    this.orderItemRepository = orderItemRepository;
    this.bookService = bookService;
  }

  @Transactional
  public Order placeOrder(User user, OrderRequest request) {
    Order order = Order.builder()
        .user(user)
        .status(Order.Status.PENDING)
        .paymentStatus(Order.PaymentStatus.UNPAID)
        .build();
    order = orderRepository.save(order);

    List<OrderItem> items = new ArrayList<>();
    for (OrderRequest.Item i : request.getItems()) {
      // Reduce stock
      bookService.reduceStock(i.getBookId(), i.getQuantity());
      Book book = bookService.get(i.getBookId());
      double total = book.getPrice() * i.getQuantity();
      OrderItem item = OrderItem.builder()
          .order(order)
          .book(book)
          .quantity(i.getQuantity())
          .totalPrice(total)
          .build();
      items.add(orderItemRepository.save(item));
    }
    order.setItems(items);
    return orderRepository.save(order);
  }

  public Order get(Long id) {
    return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
  }

  public List<Order> all() {
    return orderRepository.findAll();
  }

  public Order updateStatus(Long id, Order.Status status) {
    Order o = get(id);
    o.setStatus(status);
    return orderRepository.save(o);
  }
}
