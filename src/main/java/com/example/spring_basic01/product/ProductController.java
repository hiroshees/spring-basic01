package com.example.spring_basic01.product;

import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {
  private final ProductService service;

  public ProductController(ProductService service) {
    this.service = service;
  }

  // @GetMapping("/products")
  // public String list(Model model) {
  // model.addAttribute("products", service.findAll());
  // return "product/list"; // templates/product/list.html
  // }

  @GetMapping("/products")
  public String list(
      @RequestParam(defaultValue = "") String keyword,
      @PageableDefault(size = 2, sort = "id") Pageable pageable, 
      Model model) {
    model.addAttribute("products", service.search(keyword, pageable));
    model.addAttribute("keyword", keyword);
    return "product/list";
  }

  @GetMapping("/products/new")
  public String newForm(Model model) {
    model.addAttribute("product", new ProductForm());
    return "product/form";
  }

  @PostMapping("/products")
  public String create(@Valid @ModelAttribute("product") ProductForm form, BindingResult result) {
    form.setId(null); // 新規登録ではIDを受け付けない
    if (result.hasErrors()) {
      return "product/form";
    }
    service.save(form.toProduct());
    return "redirect:/products";
  }

  @GetMapping("/products/{id}")
  public String detail(@PathVariable Long id, Model model) {
    model.addAttribute("product", service.findById(id));
    return "product/detail";
  }

  @GetMapping("/products/{id}/edit")
  public String editForm(@PathVariable Long id, Model model) {
    model.addAttribute("product", ProductForm.from(service.findById(id)));
    return "product/form";
  }

  @PostMapping("/products/{id}")
  public String update(@PathVariable Long id, @Valid @ModelAttribute("product") ProductForm form,
      BindingResult result) {
    form.setId(id);
    if (result.hasErrors()) {
      return "product/form";
    }
    service.save(form.toProduct());
    return "redirect:/products/{id}";
  }

  @PostMapping("/products/{id}/delete")
  public String delete(@PathVariable Long id) {
    service.delete(id);
    return "redirect:/products";
  }
}
