package com.example.spring_basic01.security;

import java.security.Principal;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class LoginUserAdvice {
  @ModelAttribute("username")
  String username(Principal principal) {
    return principal == null ? null : principal.getName();
  }
}
