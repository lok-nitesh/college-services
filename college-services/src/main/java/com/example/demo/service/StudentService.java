package com.example.demo.service;

import com.example.demo.entity.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {

    Student saveStudent(Student student);

    List<Student> getAllStudents();

    Optional<Student> getStudentById(Long id);

    Student updateStudentMobile(Long id, String mobile);

    void deleteStudent(Long id);

    long countStudents();
}