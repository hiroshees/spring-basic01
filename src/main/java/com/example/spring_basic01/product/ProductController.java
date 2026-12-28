package com.example.spring_basic01.product;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {
  private final ProductService service;

  public ProductController(ProductService service) {
    this.service = service;
  }

  @GetMapping("/products")
  public String list(Model model) {
    model.addAttribute("products", service.findAll());
    return "product/list"; // templates/product/list.html
  }
}
