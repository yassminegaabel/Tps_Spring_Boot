package com.example.student_portal.service;

import java.util.List;
import java.util.Optional;

import com.example.student_portal.model.Student;

public interface StudentService {
    List<Student> getAllStudents();
    Optional<Student> getStudentById(Long id);
    Student saveStudent(Student student);
    void deleteStudent(Long id);
}