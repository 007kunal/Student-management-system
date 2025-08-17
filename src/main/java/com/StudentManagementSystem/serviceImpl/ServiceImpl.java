package com.StudentManagementSystem.serviceImpl;

import com.StudentManagementSystem.entity.Student;
import com.StudentManagementSystem.repository.StudentRepository;
import com.StudentManagementSystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service // this class will be for bussienss logic
public class ServiceImpl implements StudentService {
    @Autowired
    com.StudentManagementSystem.repository.StudentRepository StudentReposistory;
    @Override
    public List<Student> getAllStudents() {
        List<Student>list= StudentReposistory.findAll();
        return  list;
    }

    @Override
    public Student getById(int id) {
        return StudentReposistory.findById(id).get();
    }

    @Override
    public void deleteById(int id) {
        StudentReposistory.deleteById(id);
    }

    @Override
    public  Student saveStudent(Student student){
        return StudentReposistory.save(student);
    }
}
