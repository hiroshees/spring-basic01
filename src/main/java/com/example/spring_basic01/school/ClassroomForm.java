package com.example.spring_basic01.school;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClassroomForm {
  @NotBlank(message = "クラス名を入力してください")
  private String name;
}
