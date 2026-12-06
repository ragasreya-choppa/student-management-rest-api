package com.example.springdemo;

import com.fasterxml.jackson.annotation.JsonCreator;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.example.springdemo.entity.StudentProfile;
import com.example.springdemo.entity.Course;
import com.example.springdemo.entity.Club;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "spring_students")
public class Student
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Integer studentId;

    @NotBlank(message = "Student name is required")
    @Column(name = "student_name")
    @Size(max = 100, message = "Student name must not exceed 100 characters")
    private String studentName;

    @NotBlank(message = "Student course is required")
    @Column(name = "student_course")
    @Size(max = 100, message = "Student course must not exceed 100 characters")
    private String studentCourse;

    // One-to-One Relationship
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "profile_id", unique = true)
    private StudentProfile studentProfile;

    // Many-to-One Relationship
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id")
    private Course course;

    // Many-to-Many Relationship
    @ManyToMany
    @JoinTable(name = "student_clubs",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "club_id")
    )
    private Set<Club> clubs = new HashSet<>();

    // No-argument constructor
    @JsonCreator
    public Student()
    {
    }

    // Constructor with student ID
    public Student(int studentId, String studentName, String studentCourse)
    {
        this.studentId = studentId;
        this.studentName = studentName;
        this.studentCourse = studentCourse;
    }

    // Constructor without student ID
    public Student(String studentName, String studentCourse)
    {
        this.studentName = studentName;
        this.studentCourse = studentCourse;
    }

    // Getters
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

    public StudentProfile getStudentProfile()
    {
        return studentProfile;
    }

    public Course getCourse()
    {
        return course;
    }

    public Set<Club> getClubs()
    {
        return clubs;
    }

    // Setters
    public void setStudentId(int studentId)
    {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }

    public void setStudentCourse(String studentCourse)
    {
        this.studentCourse = studentCourse;
    }

    public void setStudentProfile(StudentProfile studentProfile)
    {
        this.studentProfile = studentProfile;
    }

    public void setCourse(Course course)
    {
        this.course = course;
    }

    // Helper Methods
    public void addClub(Club club)
    {
        clubs.add(club);
        club.getStudents().add(this);
    }

    public void removeClub(Club club)
    {
        clubs.remove(club);
        club.getStudents().remove(this);
    }
}