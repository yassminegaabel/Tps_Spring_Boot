package com.example.student_api.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.student_api.exception.ResourceNotFoundException;
import com.example.student_api.model.Student;
import com.example.student_api.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // CREATE
    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // READ ALL
    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // READ ONE
    @Override
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }

    // UPDATE
    @Override
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = getStudentById(id); // déjà lance ResourceNotFoundException si pas trouvé

        student.setFirstName(studentDetails.getFirstName());
        student.setLastName(studentDetails.getLastName());
        student.setEmail(studentDetails.getEmail());
        student.setMajor(studentDetails.getMajor());

        return studentRepository.save(student);
    }

    // DELETE
    @Override
    public void deleteStudent(Long id) {
        Student student = getStudentById(id); // déjà lance ResourceNotFoundException si pas trouvé
        studentRepository.delete(student);
    }
}