package com.example.springdemo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer courseId;

    @Column(nullable = false)
    private String courseName;

    private Integer durationInMonths;

    public Course()
    {
    }

    public Course(String courseName,
                  Integer durationInMonths)
    {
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

    public void setCourseName(String courseName)
    {
        this.courseName = courseName;
    }

    public void setDurationInMonths(Integer durationInMonths)
    {
        this.durationInMonths = durationInMonths;
    }
}