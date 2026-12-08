package com.example.springdemo.service;

import com.example.springdemo.Student;
import com.example.springdemo.dto.CourseRequestDTO;
import com.example.springdemo.dto.CourseResponseDTO;
import com.example.springdemo.entity.Course;
import com.example.springdemo.mapper.CourseMapper;
import com.example.springdemo.repository.CourseRepository;
import com.example.springdemo.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final CourseMapper courseMapper;

    public CourseService(CourseRepository courseRepository, StudentRepository studentRepository, CourseMapper courseMapper)
    {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.courseMapper = courseMapper;
    }

    //Create a Course
    public CourseResponseDTO createCourse(CourseRequestDTO requestDTO)
    {
        Course course = courseMapper.toEntity(requestDTO);
        Course savedCourse = courseRepository.save(course);
        return courseMapper.toResponseDTO(savedCourse);
    }

    //Retrieve All Courses
    public List<CourseResponseDTO> getAllCourses()
    {
        List<Course> courses = courseRepository.findAll();
        List<CourseResponseDTO> responseDTOs = new ArrayList<>();
        for(Course course: courses)
        {
            responseDTOs.add(courseMapper.toResponseDTO(course));
        }
        return responseDTOs;
    }

    //Assign a Course to a Student
    @Transactional
    public CourseResponseDTO assignCourseToStudent(int studentId, int courseId)
    {
        Student student = studentRepository.findById(studentId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student Not Found"));

        Course course = courseRepository.findById(courseId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course Not Found"));

        student.setCourse(course);
        studentRepository.save(student);
        return courseMapper.toResponseDTO(course);
    }

    //Retrieve a Student's Assigned Course
    @Transactional(readOnly = true)
    public CourseResponseDTO getStudentCourse(int studentId)
    {
        Student student = studentRepository.findById(studentId).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student Not Found"));

        Course course = student.getCourse();

        if (course == null)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course Not Found");
        }
        return courseMapper.toResponseDTO(course);
    }
}
