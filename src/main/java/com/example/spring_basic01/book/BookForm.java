package com.example.spring_basic01.book;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookForm {
  private Long id;

  @NotBlank(message = "書名を入力してください")
  private String title;

  @NotNull(message = "出版年を入力してください")
  private Integer publishedYear;

  @NotNull(message = "著者を選んでください")
  private Long authorId; // Authorそのものではなく、IDを受け取る

  public static BookForm from(Book book) {
    BookForm form = new BookForm();
    form.id = book.getId();
    form.title = book.getTitle();
    form.publishedYear = book.getPublishedYear();
    form.authorId = book.getAuthor().getId();
    return form;
  }
}
