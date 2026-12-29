package com.example.spring_basic01.school;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ScoreForm {
  @NotBlank(message = "教科を入力してください")
  private String subject;

  @NotNull(message = "点数を入力してください")
  @Min(value = 0, message = "点数は0以上です")
  @Max(value = 100, message = "点数は100以下です")
  private Integer points;
}
