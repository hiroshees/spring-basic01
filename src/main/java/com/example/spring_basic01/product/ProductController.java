package com.example.spring_basic01.product;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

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

  @GetMapping("/products/new")
  public String newForm(Model model) {
    model.addAttribute("product", new Product()); // 空のフォーム用
    return "product/form";
  }

  @PostMapping("/products")
  public String create(@ModelAttribute Product product) {
    service.save(product);
    return "redirect:/products";
  }

  @GetMapping("/products/{id}")
  public String detail(@PathVariable Long id, Model model) {
    model.addAttribute("product", service.findById(id));
    return "product/detail";
  }

  @GetMapping("/products/{id}/edit")
  public String editForm(@PathVariable Long id, Model model) {
    model.addAttribute("product", service.findById(id)); // 今の値を入れて表示
    return "product/form";
  }

  @PostMapping("/products/{id}")
  public String update(@PathVariable Long id, @ModelAttribute Product product) {
    product.setId(id); // URLのIDを使う
    service.save(product);
    return "redirect:/products/{id}";
  }

  @PostMapping("/products/{id}/delete")
  public String delete(@PathVariable Long id) {
    service.delete(id);
    return "redirect:/products";
  }
}
