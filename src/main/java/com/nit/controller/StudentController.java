package com.nit.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.dto.StudentDTO;
import com.nit.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(
            StudentService studentService) {

        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<List<StudentDTO>>
    getAllStudents() {

        return ResponseEntity.ok(
                studentService.getAllStudents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO>
    getStudent(@PathVariable Long id) {

        return ResponseEntity.ok(
                studentService.getStudentById(id));
    }

    @PostMapping
    public ResponseEntity<StudentDTO>
    addStudent(@RequestBody StudentDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.addStudent(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO>
    updateStudent(
            @PathVariable Long id,
            @RequestBody StudentDTO dto) {

        return ResponseEntity.ok(
                studentService.updateStudent(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void>
    deleteStudent(@PathVariable Long id) {

        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }
}