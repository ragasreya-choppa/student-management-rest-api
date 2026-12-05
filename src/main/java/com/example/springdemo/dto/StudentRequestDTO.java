package com.example.springdemo.dto;

import jakarta.validation.constraints.NotBlank;

public class StudentRequestDTO {
    @NotBlank(message = "Student name must not be blank")
    private String studentName;

    @NotBlank(message = "Student Course must not be blank")
    private String studentCourse;

    public StudentRequestDTO(){}

    public StudentRequestDTO(String studentName, String studentCourse)
    {
        this.studentName = studentName;
        this.studentCourse = studentCourse;
    }

    public String getStudentName()
    {
        return studentName;
    }
    public String getStudentCourse()
    {
        return studentCourse;
    }

    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }
    public void setStudentCourse(String studentCourse)
    {
        this.studentCourse = studentCourse;
    }
}
