package com.example.spring_basic01.todo;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TodoService {
  private final TodoRepository repository;

  public TodoService(TodoRepository repository) {
    this.repository = repository;
  }

  public List<Todo> findAll() {
    return repository.findAll();
  }

  public void save(Todo todo) {
    repository.save(todo);
  }

  public Todo findById(Long id) {
    return repository.findById(id).orElseThrow();
  }

  public void delete(Long id) {
    repository.deleteById(id);
  }
}
