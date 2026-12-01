package com.example.SpringMVCDemo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.SpringMVCDemo.entity.Student;
import com.example.SpringMVCDemo.repository.StudentRepository;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq) {
        return studentRepository.save(studentReq);
    }

    public Student getStudent(Long id) {
        return studentRepository.findById(id);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

}
