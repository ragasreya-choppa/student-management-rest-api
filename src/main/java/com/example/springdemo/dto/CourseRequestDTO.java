package com.example.springdemo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class CourseRequestDTO
{
    @NotBlank(message = "Course name is required")
    private String courseName;

    @NotNull(message = "Course duration is required")
    @Positive(message = "Course duration must be positive")
    private Integer durationInMonths;

    public CourseRequestDTO()
    {
    }

    public CourseRequestDTO(String courseName,
                            Integer durationInMonths)
    {
        this.courseName = courseName;
        this.durationInMonths = durationInMonths;
    }

    public String getCourseName()
    {
        return courseName;
    }

    public Integer getDurationInMonths()
    {
        return durationInMonths;
    }

    public void setCourseName(String courseName)
    {
        this.courseName = courseName;
    }

    public void setDurationInMonths(Integer durationInMonths)
    {
        this.durationInMonths = durationInMonths;
    }
}
