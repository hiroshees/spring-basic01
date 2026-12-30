package com.example.spring_basic01.mybatis;

import com.example.spring_basic01.product.Product;
import com.example.spring_basic01.product.ProductRequest;
import com.example.spring_basic01.product.ProductResponse;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mybatis/products")
public class MyBatisProductController {
  private final ProductMapper mapper;

  public MyBatisProductController(ProductMapper mapper) {
    this.mapper = mapper;
  }

  @GetMapping
  public List<ProductResponse> list(@RequestParam(defaultValue = "") String keyword) {
    return mapper.search(keyword).stream().map(ProductResponse::from).toList();
  }

  @GetMapping("/{id}")
  public ProductResponse detail(@PathVariable Long id) {
    Product product = mapper.findById(id);
    if (product == null) { // MyBatisは、見つからないとnull
      throw new NoSuchElementException();
    }
    return ProductResponse.from(product);
  }

  @PostMapping
  public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
    Product product = request.toProduct(null);
    mapper.insert(product);
    return ResponseEntity.created(URI.create("/api/mybatis/products/" + product.getId()))
        .body(ProductResponse.from(product));
  }

  @PutMapping("/{id}")
  public ProductResponse update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) {
    Product product = request.toProduct(id);
    if (mapper.update(product) == 0) {
      throw new NoSuchElementException();
    }
    return ProductResponse.from(product);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    if (mapper.delete(id) == 0) {
      throw new NoSuchElementException();
    }
    return ResponseEntity.noContent().build();
  }
}
