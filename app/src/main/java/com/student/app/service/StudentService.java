package com.student.app.service;

import com.student.app.model.Student;
import com.student.app.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repository;

    // ✅ CREATE
    public void createStudent(Student student) {
        validate(student);
        repository.save(student);
    }

    // ✅ READ ALL
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // ✅ READ BY ID
    public Student getStudentById(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    // ✅ UPDATE
    public void updateStudent(Integer id, Student student) {
        validate(student);

        // check if exists
        repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        repository.update(id, student);
    }

    // ✅ DELETE
    public void deleteStudent(Integer id) {
        repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        repository.delete(id);
    }

    // 🔒 BASIC VALIDATION
    private void validate(Student student) {
        if (student.getName() == null || student.getName().isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if (student.getEmail() == null || student.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        if (student.getCourse() == null || student.getCourse().isBlank()) {
            throw new IllegalArgumentException("Course is required");
        }
    }
}