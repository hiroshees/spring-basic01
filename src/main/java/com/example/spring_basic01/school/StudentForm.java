package com.example.spring_basic01.school;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentForm {
  @NotBlank(message = "生徒の名前を入力してください")
  private String name;
}
