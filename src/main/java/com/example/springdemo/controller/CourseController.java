package com.example.springdemo.controller;

import com.example.springdemo.dto.CourseRequestDTO;
import com.example.springdemo.dto.CourseResponseDTO;
import com.example.springdemo.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService)
    {
        this.courseService = courseService;
    }

    //Create a course
    @PostMapping("/courses")
    public ResponseEntity<CourseResponseDTO> createCourse(@Valid @RequestBody CourseRequestDTO courseRequestDTO)
    {
        CourseResponseDTO responseDTO = courseService.createCourse(courseRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    //Retrieve All Courses
    @GetMapping("/courses")
    public List<CourseResponseDTO> getAllCourses()
    {
        return courseService.getAllCourses();
    }

    //Assign a course to a student
    @PutMapping("/students/{studentId}/course/{courseId}")
    public ResponseEntity<CourseResponseDTO> assignCourseToStudent(@PathVariable int studentId, @PathVariable int courseId)
    {
        CourseResponseDTO responseDTO = courseService.assignCourseToStudent(studentId, courseId);
        return ResponseEntity.ok(responseDTO);
    }

    //Retrieve a student's assigned course
    @GetMapping("/students/{studentId}/course")
    public CourseResponseDTO getStudentCourse(@PathVariable int studentId)
    {
        return courseService.getStudentCourse(studentId);
    }

}
