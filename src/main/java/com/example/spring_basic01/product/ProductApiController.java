package com.example.spring_basic01.product;

import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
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
@RequestMapping("/api/products")
public class ProductApiController {
  private final ProductService service;

  public ProductApiController(ProductService service) {
    this.service = service;
  }

  @GetMapping
  public PagedModel<ProductResponse> list(@RequestParam(defaultValue = "") String keyword,
      @PageableDefault(size = 10, sort = "id") Pageable pageable) {
    return new PagedModel<>(service.search(keyword, pageable).map(ProductResponse::from));
  }

  @GetMapping("/{id}")
  public ProductResponse detail(@PathVariable Long id) {
    return ProductResponse.from(service.findById(id));
  }

  @PostMapping
  public ResponseEntity<ProductResponse> create(@Valid @RequestBody ProductRequest request) {
    Product product = request.toProduct(null);
    service.save(product); // 保存するとidが入る
    return ResponseEntity.created(URI.create("/api/products/" + product.getId()))
        .body(ProductResponse.from(product));
  }

  @PutMapping("/{id}")
  public ProductResponse update(@PathVariable Long id, @Valid @RequestBody ProductRequest request) {
    service.findById(id); // 存在しなければ404
    Product product = request.toProduct(id);
    service.save(product);
    return ProductResponse.from(product);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    service.findById(id);
    service.delete(id);
    return ResponseEntity.noContent().build();
  }
}
