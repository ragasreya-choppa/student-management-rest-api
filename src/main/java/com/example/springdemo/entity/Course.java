package com.example.springdemo.entity;

import jakarta.persistence.*;
import com.example.springdemo.Student;
import java.util.ArrayList;
import java.util.List;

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

    @OneToMany(mappedBy = "course")
    private List<Student> students = new ArrayList<>();

    public Course()
    {
    }

    public Course(String courseName,
                  Integer durationInMonths)
    {
        this.courseName = courseName;
        this.durationInMonths = durationInMonths;
    }


    // getters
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

    public List<Student> getStudents()
    {
        return students;
    }


    //setters
    public void setCourseName(String courseName)
    {
        this.courseName = courseName;
    }

    public void setDurationInMonths(Integer durationInMonths)
    {
        this.durationInMonths = durationInMonths;
    }

    //methods
    public void addStudent(Student student)
    {
        if (!students.contains(student))
        {
            students.add(student);
        }

        student.setCourse(this);
    }

    public void removeStudent(Student student)
    {
        if (students.remove(student))
        {
            student.setCourse(null);
        }
    }
}