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
@RequestMapping("/students")
public class StudentController {
  private final StudentService service;

  public StudentController(StudentService service) {
    this.service = service;
  }

  @GetMapping("/{id}")
  public String detail(@PathVariable Long id, Model model) {
    model.addAttribute("student", service.findById(id));
    model.addAttribute("scoreForm", new ScoreForm());
    return "school/student";
  }

  @PostMapping("/{id}/scores")
  public String addScore(@PathVariable Long id, @Valid @ModelAttribute("scoreForm") ScoreForm form,
      BindingResult result, Model model) {
    if (result.hasErrors()) {
      model.addAttribute("student", service.findById(id));
      return "school/student";
    }
    service.addScore(id, form);
    return "redirect:/students/{id}";
  }

  @PostMapping("/{id}/scores/{scoreId}/delete")
  public String deleteScore(@PathVariable Long id, @PathVariable Long scoreId) {
    service.deleteScore(scoreId);
    return "redirect:/students/{id}";
  }
}
