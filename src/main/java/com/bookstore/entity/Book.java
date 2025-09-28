package com.bookstore.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Book {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String title;
  private String author;
  private String genre;
  @Column(unique = true)
  private String isbn;
  private Double price;

  @Column(length = 2000)
  private String description;

  private Integer stockQuantity;
  private String imageUrl;
}
