package com.example.spring_basic01.school;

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
@RequestMapping("/classrooms")
public class ClassroomController {
  private final ClassroomService service;

  public ClassroomController(ClassroomService service) {
    this.service = service;
  }

  @GetMapping
  public String list(Model model) {
    model.addAttribute("classrooms", service.findAll());
    model.addAttribute("classroomForm", new ClassroomForm());
    return "school/list";
  }

  @PostMapping
  public String create(@Valid @ModelAttribute("classroomForm") ClassroomForm form,
      BindingResult result, Model model) {
    if (result.hasErrors()) {
      model.addAttribute("classrooms", service.findAll());
      return "school/list";
    }
    service.create(form);
    return "redirect:/classrooms";
  }

  @GetMapping("/{id}")
  public String detail(@PathVariable Long id, Model model) {
    model.addAttribute("classroom", service.findById(id));
    model.addAttribute("studentForm", new StudentForm());
    return "school/classroom";
  }

  @PostMapping("/{id}/students")
  public String addStudent(@PathVariable Long id,
      @Valid @ModelAttribute("studentForm") StudentForm form, BindingResult result, Model model) {
    if (result.hasErrors()) {
      model.addAttribute("classroom", service.findById(id));
      return "school/classroom";
    }
    service.addStudent(id, form);
    return "redirect:/classrooms/{id}";
  }

  @PostMapping("/{id}/delete")
  public String delete(@PathVariable Long id) {
    service.delete(id);
    return "redirect:/classrooms";
  }
}
