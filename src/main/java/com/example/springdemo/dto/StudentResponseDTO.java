package com.example.springdemo.dto;

public class StudentResponseDTO {

    private final Integer studentId;
    private final String studentName;
    private final String studentCourse;

    public StudentResponseDTO(Integer studentId, String studentName, String studentCourse)
    {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentCourse = studentCourse;
    }

    public Integer getStudentId()
    {
        return studentId;
    }

    public String getStudentName()
    {
        return studentName;
    }

    public String getStudentCourse()
    {
        return studentCourse;
    }
}
