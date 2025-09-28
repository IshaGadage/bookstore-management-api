package com.bookstore.payload;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
  @NotNull
  private List<Item> items;

  @Data
  public static class Item {
    @NotNull
    private Long bookId;
    @Min(1)
    private Integer quantity;
  }
}
