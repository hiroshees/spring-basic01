package com.example.spring_basic01.school;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
  private final StudentRepository studentRepository;
  private final ScoreRepository scoreRepository;

  public StudentService(StudentRepository studentRepository, ScoreRepository scoreRepository) {
    this.studentRepository = studentRepository;
    this.scoreRepository = scoreRepository;
  }

  public Student findById(Long id) {
    return studentRepository.findById(id).orElseThrow();
  }

  public void addScore(Long studentId, ScoreForm form) {
    Score score = new Score();
    score.setSubject(form.getSubject());
    score.setPoints(form.getPoints());
    score.setStudent(findById(studentId));
    scoreRepository.save(score);
  }

  public void deleteScore(Long scoreId) {
    scoreRepository.deleteById(scoreId);
  }
}
