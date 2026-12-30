package com.example.spring_basic01.product;

public record ProductResponse(Long id, String name, String category, int price) {
  public static ProductResponse from(Product p) {
    return new ProductResponse(p.getId(), p.getName(), p.getCategory(), p.getPrice());
  }
}
