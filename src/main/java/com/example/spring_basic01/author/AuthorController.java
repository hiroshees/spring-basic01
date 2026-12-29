package com.example.spring_basic01.author;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthorController {
  private final AuthorService service;
  private static final String SLUG = "author";
  private static final String SLUGS = SLUG + "s";
  private static final String BASEURL = "/" + SLUGS;

  public AuthorController(AuthorService service) {
    this.service = service;
  }

  @GetMapping(BASEURL)
  public String list(Model model) {
    model.addAttribute(SLUGS, service.findAll());
    return "author/list"; // templates/product/list.html
  }

  @GetMapping(BASEURL + "/new")
  public String newForm(Model model) {
    model.addAttribute(SLUG, new AuthorForm());
    return "author/form";
  }

  @PostMapping(BASEURL)
  public String create(@Valid @ModelAttribute(SLUG) AuthorForm form, BindingResult result) {
    form.setId(null); // 新規登録ではIDを受け付けない
    if (result.hasErrors()) {
      return "author/form";
    }
    service.save(form.toAuthor());
    return "redirect:" + BASEURL;
  }

  @GetMapping(BASEURL + "/{id}")
  public String detail(@PathVariable Long id, Model model) {
    model.addAttribute(SLUG, service.findById(id));
    return "author/detail";
  }

  @GetMapping(BASEURL + "/{id}/edit")
  public String editForm(@PathVariable Long id, Model model) {
    model.addAttribute(SLUG, AuthorForm.from(service.findById(id)));
    return "author/form";
  }

  @PostMapping(BASEURL + "/{id}")
  public String update(@PathVariable Long id, @Valid @ModelAttribute(SLUG) AuthorForm form,
      BindingResult result) {
    form.setId(id);
    if (result.hasErrors()) {
      return "author/form";
    }
    service.save(form.toAuthor());
    return "redirect:" + BASEURL + "/{id}";
  }

  @PostMapping(BASEURL + "/{id}/delete")
  public String delete(@PathVariable Long id) {
    service.delete(id);
    return "redirect:" + BASEURL;
  }
}
