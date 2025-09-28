package com.bookstore.service;

import com.bookstore.entity.Book;
import com.bookstore.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookService {

  private final BookRepository bookRepository;

  public BookService(BookRepository bookRepository) {
    this.bookRepository = bookRepository;
  }

  public Page<Book> list(String q, int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    if (q == null || q.isBlank()) {
      return bookRepository.findAll(pageable);
    }
    return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(q, q, pageable);
  }

  public Book get(Long id) {
    return bookRepository.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
  }

  public Book create(Book b) {
    return bookRepository.save(b);
  }

  public Book update(Long id, Book b) {
    Book existing = get(id);
    existing.setTitle(b.getTitle());
    existing.setAuthor(b.getAuthor());
    existing.setGenre(b.getGenre());
    existing.setIsbn(b.getIsbn());
    existing.setPrice(b.getPrice());
    existing.setDescription(b.getDescription());
    existing.setStockQuantity(b.getStockQuantity());
    existing.setImageUrl(b.getImageUrl());
    return bookRepository.save(existing);
  }

  public void delete(Long id) {
    bookRepository.deleteById(id);
  }

  public void reduceStock(Long bookId, int qty) {
    Book b = get(bookId);
    int newStock = b.getStockQuantity() - qty;
    if (newStock < 0) throw new RuntimeException("Insufficient stock for book id " + bookId);
    b.setStockQuantity(newStock);
    bookRepository.save(b);
  }
}
