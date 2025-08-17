package com.StudentManagementSystem.service;


import com.StudentManagementSystem.entity.Student;

import java.util.List;

public interface StudentService {
    public Student saveStudent(Student student);
    List<Student> getAllStudents();
    public Student getById(int id);
    public void deleteById(int id);
}
