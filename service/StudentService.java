package com.example.studentapp.service;

import java.util.List;
import com.example.studentapp.model.Student;

public interface StudentService {
    Student save(Student s);
    List<Student> getAll();
    Student update(Long id, Student s);
    void delete(Long id);
}