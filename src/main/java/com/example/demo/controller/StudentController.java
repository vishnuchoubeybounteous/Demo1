package com.example.demo.controller;


import com.example.demo.entity.Student;
import com.example.demo.services.StudentService;
import com.example.demo.services.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Path;

@RestController
@RequestMapping("/api")
public class StudentController {
     @Autowired
    StudentService studentService;


     @GetMapping("/getStudent/{rollno}")
    public Student getStudentDetails(@PathVariable int rollno){
         return studentService.StudentDetails(rollno);
    }

    @PostMapping("/updateStudent")
    public Student addStudent(@RequestBody Student student){
        Path path;
         return studentService.AddStudentDetails(student);
    }
}
