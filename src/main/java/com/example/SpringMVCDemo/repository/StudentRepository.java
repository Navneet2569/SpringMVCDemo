package com.example.SpringMVCDemo.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.example.SpringMVCDemo.entity.Student;

@Repository
public class StudentRepository {
    private Map<Long, Student> studentDB;

    public StudentRepository() {
        studentDB = new HashMap<>();
    }

    public Student save(Student studentReq) {
        studentDB.put(studentReq.getId(), studentReq);
        return studentReq;
    }

    public Student findById(Long id) {
        return studentDB.getOrDefault(id, null);
    }

    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();

        for (Map.Entry<Long, Student> entry : studentDB.entrySet()) {
            students.add(entry.getValue());
        }

        return students;
    }

}
