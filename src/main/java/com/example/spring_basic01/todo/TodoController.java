package com.example.spring_basic01.todo;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class TodoController {
  private final TodoService service;
  private static final String SLUG = "todo";
  private static final String SLUGS = SLUG + "s";
  private static final String BASEURL = "/" + SLUGS;

  public TodoController(TodoService service) {
    this.service = service;
  }

  @GetMapping(BASEURL)
  public String list(Model model) {
    model.addAttribute(SLUGS, service.findAll());
    return "todo/list";
  }

  @GetMapping(BASEURL + "/new")
  public String newForm(Model model) {
    model.addAttribute(SLUG, new TodoForm());
    return "todo/form";
  }

  @PostMapping(BASEURL)
  public String create(@Valid @ModelAttribute(SLUG) TodoForm form, BindingResult result) {
    form.setId(null); // 新規登録ではIDを受け付けない
    if (result.hasErrors()) {
      return "todo/form";
    }
    service.save(form.toTodo());
    return "redirect:/todos";
  }

  @GetMapping(BASEURL + "/{id}")
  public String detail(@PathVariable Long id, Model model) {
    model.addAttribute(SLUG, service.findById(id));
    return "todo/detail";
  }

  @GetMapping(BASEURL + "/{id}/edit")
  public String editForm(@PathVariable Long id, Model model) {
    model.addAttribute(SLUG, TodoForm.from(service.findById(id)));
    return "todo/form";
  }

  @PostMapping(BASEURL + "/{id}")
  public String update(@PathVariable Long id, @Valid @ModelAttribute(SLUG) TodoForm form,
      BindingResult result) {
    form.setId(id);
    if (result.hasErrors()) {
      return "todo/form";
    }
    service.save(form.toTodo());
    return "redirect:/todos/{id}";
  }

  @PostMapping(BASEURL + "/{id}/delete")
  public String delete(@PathVariable Long id) {
    service.delete(id);
    return "redirect:/todos";
  }
}
