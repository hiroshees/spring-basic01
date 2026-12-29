package com.example.spring_basic01.book;

import com.example.spring_basic01.author.Author;
import com.example.spring_basic01.author.AuthorRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BookService {
  private final BookRepository repository;
  private final AuthorRepository authorRepository;

  public BookService(BookRepository repository, AuthorRepository authorRepository) {
    this.repository = repository;
    this.authorRepository = authorRepository;
  }

  public List<Book> findAll() {
    return repository.findAll();
  }

  public List<Author> findAuthors() {
    return authorRepository.findAll();
  }

  public Book findById(Long id) {
    return repository.findById(id).orElseThrow();
  }

  public void save(BookForm form) {
    Author author = authorRepository.findById(form.getAuthorId()).orElseThrow();
    Book book = new Book();
    book.setId(form.getId());
    book.setTitle(form.getTitle());
    book.setPublishedYear(form.getPublishedYear());
    book.setAuthor(author);
    repository.save(book);
  }

  public void delete(Long id) {
    repository.deleteById(id);
  }
}
