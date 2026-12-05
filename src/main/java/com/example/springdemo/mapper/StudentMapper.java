package com.example.springdemo.mapper;

import com.example.springdemo.Student;
import com.example.springdemo.dto.StudentRequestDTO;
import com.example.springdemo.dto.StudentResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequestDTO requestDTO)
    {
        return new Student(requestDTO.getStudentName(), requestDTO.getStudentCourse());
    }

    public StudentResponseDTO toResponseDTO(Student student)
    {
        return new StudentResponseDTO(student.getStudentId(), student.getStudentName(), student.getStudentCourse());
    }

    public void updateEntity(Student student, StudentRequestDTO requestDTO)
    {
        student.setStudentName(requestDTO.getStudentName());
        student.setStudentCourse(requestDTO.getStudentCourse());
    }

}
