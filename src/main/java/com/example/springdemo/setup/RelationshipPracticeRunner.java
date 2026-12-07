package com.example.springdemo.setup;

import com.example.springdemo.Student;
import com.example.springdemo.entity.Club;
import com.example.springdemo.entity.Course;
import com.example.springdemo.entity.StudentProfile;
import com.example.springdemo.repository.ClubRepository;
import com.example.springdemo.repository.CourseRepository;
import com.example.springdemo.repository.StudentProfileRepository;
import com.example.springdemo.repository.StudentRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;


@Component
@ConditionalOnProperty(name = "app.relationships.practice-enabled", havingValue = "true")
public class RelationshipPracticeRunner implements ApplicationRunner {

    private final StudentRepository studentRepository;
    private final StudentProfileRepository studentProfileRepository;
    private final CourseRepository courseRepository;
    private final ClubRepository clubRepository;

    public RelationshipPracticeRunner(
            StudentRepository studentRepository,
            StudentProfileRepository studentProfileRepository,
            CourseRepository courseRepository,
            ClubRepository clubRepository) {
        this.studentRepository = studentRepository;
        this.studentProfileRepository = studentProfileRepository;
        this.courseRepository = courseRepository;
        this.clubRepository = clubRepository;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        // Create and save student profiles
        StudentProfile profile1 = new StudentProfile("manu@example.com", "555-0101", "Denver");
        StudentProfile profile2 = new StudentProfile("ananya@example.com", "555-0102", "Chicago");

        StudentProfile savedProfile1 = studentProfileRepository.save(profile1);
        StudentProfile savedProfile2 = studentProfileRepository.save(profile2);

        // create and save a course
        Course javaCourse = new Course("Java", 3);

        Course savedCourse = courseRepository.save(javaCourse);

        // Create and save clubs
        Club codingClub = new Club("CodingClub");
        Club AiClub = new Club("AI Club");

        Club savedCodingClub = clubRepository.save(codingClub);
        Club savedAiClub = clubRepository.save(AiClub);

        //Create Students
        Student student1 = new Student("Manu", "DTO");
        Student student2 = new Student("Ananya", "JPA");


        //Establish One-to-One Relationship
        student1.setStudentProfile(savedProfile1);
        student2.setStudentProfile(savedProfile2);

        // Establish Many-to-One and One-to-Many Relationships
        savedCourse.addStudent(student1);
        savedCourse.addStudent(student2);

        //Establish Many-to-Many Relationship
        student1.addClub(savedCodingClub);
        student1.addClub(savedAiClub);
        student2.addClub(savedCodingClub);

        // Save Students
        Student savedStudent1 = studentRepository.save(student1);
        Student savedStudent2 = studentRepository.save(student2);

        //Flush pending Database Operations
        studentRepository.flush();

        //Display Relationship information
        System.out.println("=====JPA Relationships=====");
        System.out.println("Student 1 ID: " + savedStudent1.getStudentId());

        System.out.println("Student 2 ID: " + savedStudent2.getStudentId());

        System.out.println("Student 1 Profile: " + savedStudent1.getStudentProfile().getEmail());

        System.out.println("Student 2 Profile: " + savedStudent2.getStudentProfile().getEmail());

        System.out.println("Course: " + savedCourse.getCourseName());

        System.out.println("Total Students in Course: " + savedCourse.getStudents().size());

        System.out.println("Manu's Clubs: " + savedStudent1.getClubs().size());

        System.out.println("Ananya's Clubs: " + savedStudent2.getClubs().size());

        System.out.println("Coding Club Members: " + savedCodingClub.getStudents().size());

        System.out.println("AI Club Members: " + savedAiClub.getStudents().size());

        System.out.println("=====================================");

    }
}
