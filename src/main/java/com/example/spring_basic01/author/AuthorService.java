package com.example.spring_basic01.author;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AuthorService {
  private final AuthorRepository repository;

  public AuthorService(AuthorRepository repository) {
    this.repository = repository;
  }

  public List<Author> findAll() {
    return repository.findAll();
  }

  public void save(Author author) {
    repository.save(author);
  }

  public Author findById(Long id) {
    return repository.findById(id).orElseThrow();
  }

  public void delete(Long id) {
    repository.deleteById(id);
  }
}
