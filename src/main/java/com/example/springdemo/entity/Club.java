package com.example.springdemo.entity;

import com.example.springdemo.Student;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "clubs")
public class Club
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer clubId;

    @Column(nullable = false)
    private String clubName;

    @ManyToMany(mappedBy = "clubs")
    private Set<Student> students = new HashSet<>();

    public Club()
    {
    }

    public Club(String clubName)
    {
        this.clubName = clubName;
    }

    public Integer getClubId()
    {
        return clubId;
    }

    public String getClubName()
    {
        return clubName;
    }

    public void setClubName(String clubName)
    {
        this.clubName = clubName;
    }

    public Set<Student> getStudents()
    {
        return students;
    }
}