package com.example.spring_basic01.todo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

public class TodoForm {
  private Long id;

  @NotBlank(message = "タイトルを入力してください")
  @Size(max = 50, message = "タイトルは50文字以内です")
  private String title;

  @NotNull(message = "期限を入力してください")
  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate dueDate;

  private boolean done;

  public static TodoForm from(Todo p) {
    TodoForm form = new TodoForm();
    form.id = p.getId();
    form.title = p.getTitle();
    form.dueDate = p.getDueDate();
    form.done = p.isDone();
    return form;
  }

  public Todo toTodo() {
    Todo p = new Todo();
    p.setId(id);
    p.setTitle(title);
    p.setDueDate(dueDate);
    p.setDone(done);
    return p;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  public void setDueDate(LocalDate dueDate) {
    this.dueDate = dueDate;
  }

  public boolean isDone() {
    return done;
  }

  public void setDone(boolean done) {
    this.done = done;
  }

}
