package com.example.springdemo.dto;

public class CourseResponseDTO
{
    private final Integer courseId;
    private final String courseName;
    private final Integer durationInMonths;

    public CourseResponseDTO(Integer courseId,
                             String courseName,
                             Integer durationInMonths)
    {
        this.courseId = courseId;
        this.courseName = courseName;
        this.durationInMonths = durationInMonths;
    }

    public Integer getCourseId()
    {
        return courseId;
    }

    public String getCourseName()
    {
        return courseName;
    }

    public Integer getDurationInMonths()
    {
        return durationInMonths;
    }
}