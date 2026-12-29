package com.example.spring_basic01.school;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ClassroomService {
  private final ClassroomRepository classroomRepository;
  private final StudentRepository studentRepository;

  public ClassroomService(ClassroomRepository classroomRepository,
      StudentRepository studentRepository) {
    this.classroomRepository = classroomRepository;
    this.studentRepository = studentRepository;
  }

  public List<Classroom> findAll() {
    return classroomRepository.findAllByOrderByNameAsc();
  }

  public Classroom findById(Long id) {
    return classroomRepository.findById(id).orElseThrow();
  }

  public void create(ClassroomForm form) {
    Classroom classroom = new Classroom();
    classroom.setName(form.getName());
    classroomRepository.save(classroom);
  }

  public void addStudent(Long classroomId, StudentForm form) {
    Student student = new Student();
    student.setName(form.getName());
    student.setClassroom(findById(classroomId)); // 親をセット
    studentRepository.save(student);
  }

  public void delete(Long id) {
    classroomRepository.deleteById(id); // 生徒と点数も削除される
  }
}
