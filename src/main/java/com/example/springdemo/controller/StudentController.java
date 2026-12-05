package com.example.springdemo.controller;

import com.example.springdemo.dto.StudentRequestDTO;
import com.example.springdemo.dto.StudentResponseDTO;
import com.example.springdemo.service.StudentService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;
import java.util.List;

@RestController
public class StudentController
{
    private final StudentService studentService;

    public StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    // GET ALL STUDENTS
    @GetMapping("/students")
    public List<StudentResponseDTO> getAllStudents()
    {
        return studentService.getAllStudents();
    }

    // GET STUDENT BY ID
    @GetMapping("/students/{id}")
    public StudentResponseDTO getStudentById(@PathVariable int id)
    {
        return studentService.getStudentById(id);
    }

    // CREATE STUDENT
    @PostMapping("/students")
    public ResponseEntity<StudentResponseDTO> createStudent(
            @Valid @RequestBody StudentRequestDTO requestDTO)
    {
        StudentResponseDTO responseDTO = studentService.createStudent(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    // UPDATE STUDENT
    @PutMapping("/students/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(@PathVariable int id, @Valid @RequestBody StudentRequestDTO requestDTO)
    {
        return ResponseEntity.ok(studentService.updateStudent(id, requestDTO));
    }

    // DELETE STUDENT
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/students/{id}")
    public void deleteStudent(@PathVariable int id)
    {
        studentService.deleteStudent(id);
    }
}