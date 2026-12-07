package com.example.springdemo.mapper;

import com.example.springdemo.entity.Course;
import com.example.springdemo.dto.CourseRequestDTO;
import com.example.springdemo.dto.CourseResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper
{
    public Course toEntity(CourseRequestDTO requestDTO)
    {
        return new Course(
                requestDTO.getCourseName(),
                requestDTO.getDurationInMonths()
        );
    }

    public CourseResponseDTO toResponseDTO(Course course)
    {
        return new CourseResponseDTO(
                course.getCourseId(),
                course.getCourseName(),
                course.getDurationInMonths()
        );
    }
}