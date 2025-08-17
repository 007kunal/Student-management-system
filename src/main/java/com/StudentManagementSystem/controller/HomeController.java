package com.StudentManagementSystem.controller;

import com.StudentManagementSystem.entity.Student;
import com.StudentManagementSystem.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class HomeController {

    private final StudentService service;

    public HomeController(StudentService service) {
        this.service = service;
    }

    // Home Page
    @GetMapping("/home")
    public String home() {
        return "home"; // returns home.html
    }

    // Show all students
    @GetMapping("/students")
    public String getAllStudents(Model model) {
        model.addAttribute("students", service.getAllStudents());
        return "students"; // students.html
    }

    // Show form to create a new student
    @GetMapping("/students/new")
    public String createStudentForm(Model model) {
        Student student = new Student();
        model.addAttribute("student", student); // ✅ singular
        return "create-student"; // create-student.html
    }

    // Save student
    @PostMapping("/students")
    public String saveStudent(@ModelAttribute("student") Student student) {
        service.saveStudent(student); // ✅ fixed typo
        return "redirect:/students";
    }
    //update student
    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable int id, Model model){
        model.addAttribute("student",service.getById(id));
        return "edit_student";


    }

    @PostMapping("/students/edit/{id}")
    public String updateStudent(@PathVariable int id, @ModelAttribute("student") Student student) {
        Student existingStudent = service.getById(id);
        existingStudent.setFirstName(student.getFirstName());
        existingStudent.setLastName(student.getLastName());
        existingStudent.setEmail(student.getEmail());
        service.saveStudent(existingStudent); // saves the updated student
        return "redirect:/students"; // redirect to student list
    }


    //delete student
    @GetMapping("/students/delete/{id}")
    public String deleteById(@PathVariable int id){
        service.deleteById(id);

        return "redirect:/students";
    }




}
