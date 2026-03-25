package com.example.student_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.student_api.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // Spring Data JPA provides basic CRUD operations automatically!
}