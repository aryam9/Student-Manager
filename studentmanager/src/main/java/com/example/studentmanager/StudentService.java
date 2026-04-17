package com.example.studentmanager;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;

    public ArrayList<Student> getAllStudents() {
        return new ArrayList<>(repository.findAll());
    }

    public Student getStudentById(int id) {
        return repository.findById(id)
            .orElseThrow(() -> new StudentNotFoundException(id));
    }

    public Student addStudent(Student student) {
        if (student.getGrade() < 0 || student.getGrade() > 100) {
            throw new IllegalArgumentException("Grade must be between 0 and 100.");
        }
        return repository.save(student);
    }

    public ArrayList<Student> searchByName(String name) {
        return new ArrayList<>(repository.findByNameContainingIgnoreCase(name));
    }

    public void deleteStudent(int id) {
        getStudentById(id);
        repository.deleteById(id);
    }
}