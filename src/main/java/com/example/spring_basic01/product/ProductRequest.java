package com.example.spring_basic01.product;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProductRequest(@NotBlank(message = "商品名を入力してください") @Size(max = 50) String name,
    @NotBlank(message = "分類を入力してください") @Size(max = 30) String category,
    @NotNull(message = "価格を入力してください") @Min(0) Integer price) {

  public Product toProduct(Long id) {
    Product p = new Product();
    p.setId(id);
    p.setName(name);
    p.setCategory(category);
    p.setPrice(price);
    return p;
  }
}
