package com.example.spring_basic01.book;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/books")
public class BookController {
  private final BookService service;

  public BookController(BookService service) {
    this.service = service;
  }

  @GetMapping
  public String list(Model model) {
    model.addAttribute("books", service.findAll());
    return "book/list";
  }

  @GetMapping("/new")
  public String newForm(Model model) {
    model.addAttribute("book", new BookForm());
    model.addAttribute("authors", service.findAuthors());
    return "book/form";
  }

  @GetMapping("/{id}/edit")
  public String editForm(@PathVariable Long id, Model model) {
    model.addAttribute("book", BookForm.from(service.findById(id)));
    model.addAttribute("authors", service.findAuthors());
    return "book/form";
  }

  @PostMapping
  public String create(@Valid @ModelAttribute("book") BookForm form, BindingResult result,
      Model model) {
    form.setId(null);
    return save(form, result, model);
  }

  @PostMapping("/{id}")
  public String update(@PathVariable Long id, @Valid @ModelAttribute("book") BookForm form,
      BindingResult result, Model model) {
    form.setId(id);
    return save(form, result, model);
  }

  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id) {
    service.delete(id);
    return "redirect:/books";
  }

  private String save(BookForm form, BindingResult result, Model model) {
    if (result.hasErrors()) {
      model.addAttribute("authors", service.findAuthors()); // 選択肢を再設定
      return "book/form";
    }
    service.save(form);
    return "redirect:/books";
  }
}
