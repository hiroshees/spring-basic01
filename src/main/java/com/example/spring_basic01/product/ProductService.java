package com.example.spring_basic01.product;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
  private final ProductRepository repository;

  public ProductService(ProductRepository repository) {
    this.repository = repository;
  }

  public List<Product> findAll() {
    return repository.findAll();
  }

  public void save(Product product) {
    repository.save(product);
  }

  public Product findById(Long id) {
    return repository.findById(id).orElseThrow();
  }

  public void delete(Long id) {
    repository.deleteById(id);
  }
}
