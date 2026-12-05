package com.example.springdemo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student_profiles")
public class StudentProfile
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer profileId;

    private String email;

    private String phoneNumber;

    private String address;

    public StudentProfile()
    {
    }

    public StudentProfile(String email, String phoneNumber, String address)
    {
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }

    public Integer getProfileId()
    {
        return profileId;
    }

    public String getEmail()
    {
        return email;
    }

    public String getPhoneNumber()
    {
        return phoneNumber;
    }

    public String getAddress()
    {
        return address;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber)
    {
        this.phoneNumber = phoneNumber;
    }

    public void setAddress(String address)
    {
        this.address = address;
    }
}