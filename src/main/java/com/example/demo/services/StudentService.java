package com.example.demo.services;

import com.example.demo.entity.Student;

public interface StudentService {
    public Student StudentDetails(int rollno);
    public Student AddStudentDetails(Student student);
}
