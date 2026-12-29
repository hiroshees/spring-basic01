package com.example.spring_basic01.school;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
  @Override
  @EntityGraph(attributePaths = "students")
  List<Classroom> findAll();

  @EntityGraph(attributePaths = "students")
  List<Classroom> findAllByOrderByNameAsc(); // クラス名の昇順

  @EntityGraph(attributePaths = "students")
  List<Classroom> findAllByOrderByIdDesc(); // ID降順

  @Override
  @EntityGraph(attributePaths = "students")
  Optional<Classroom> findById(Long id);
}
