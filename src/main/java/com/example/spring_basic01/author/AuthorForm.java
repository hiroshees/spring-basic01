package com.example.spring_basic01.author;

// import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
// import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthorForm {
  private Long id;

  @NotBlank(message = "著者名を入力してください")
  @Size(max = 50, message = "著者名は50文字以内です")
  private String name;

  public static AuthorForm from(Author author) {
    AuthorForm form = new AuthorForm();
    form.id = author.getId();
    form.name = author.getName();
    return form;
  }

  public Author toAuthor() {
    Author author = new Author();
    author.setId(id);
    author.setName(name);
    return author;
  }

  // public Long getId() {
  // return id;
  // }

  // public void setId(Long id) {
  // this.id = id;
  // }

  // public String getName() {
  // return name;
  // }

  // public void setName(String name) {
  // this.name = name;
  // }
}
