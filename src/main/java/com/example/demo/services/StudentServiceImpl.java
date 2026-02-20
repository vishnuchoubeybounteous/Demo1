package com.example.demo.services;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    StudentRepository studentRepository;


    @Override
    public Student StudentDetails(int rollno) {
        return studentRepository.findByRollno(rollno);
    }

    @Override
    public Student AddStudentDetails(Student student) {
        return studentRepository.save(student);
    }
}
