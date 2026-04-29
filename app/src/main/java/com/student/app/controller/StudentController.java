package com.student.app.controller;

import com.student.app.model.Student;
import com.student.app.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    // ✅ CREATE
    @PostMapping
    public ResponseEntity<Void> createStudent(@RequestBody Student student) {
        service.createStudent(student);
        return ResponseEntity
                .created(URI.create("/students"))
                .build();
    }

    // ✅ READ ALL
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(service.getAllStudents());
    }

    // ✅ READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getStudentById(id));
    }

    // ✅ UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateStudent(@PathVariable Integer id,
                                              @RequestBody Student student) {
        service.updateStudent(id, student);
        return ResponseEntity.ok().build();
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Integer id) {
        service.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}