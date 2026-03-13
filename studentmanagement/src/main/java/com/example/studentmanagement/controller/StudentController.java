package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.studentmanagement.service.StudentService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/student")
@CrossOrigin(origins ="*")
public class StudentController {
    @Autowired
    private StudentService Service;


    @PostMapping
    public Student createStudent (@RequestBody Student student){
        return Service.createStudent(student);
    }
    @GetMapping
    public List<Student> getStudent(){
        return Service.getAllStudents();
    }
    @GetMapping("/{id}")
    public Optional<Student> getStudentById(@PathVariable String id){
        return Service.getStudentById(id);
    }

}
