package com.example.springdemo.service;

import com.example.springdemo.Student;
import com.example.springdemo.StudentNotFoundException;
import com.example.springdemo.dto.StudentRequestDTO;
import com.example.springdemo.dto.StudentResponseDTO;
import com.example.springdemo.mapper.StudentMapper;
import com.example.springdemo.repository.StudentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class StudentService
{
    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper)
    {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }
// before DTO's and Mapper
//    public List<Student> getAllStudents()
//    {
//        return studentRepository.findAll();
//    }

    public List<StudentResponseDTO> getAllStudents()
    {
        List<Student> students = studentRepository.findAll();

        List<StudentResponseDTO> responseDTOs = new ArrayList<>();

        for(Student student : students)
        {
            StudentResponseDTO responseDTO =
                    studentMapper.toResponseDTO(student);

            responseDTOs.add(responseDTO);
        }

        return responseDTOs;
    }

// before DTO's and Mapper
//    public Student getStudentById(int id)
//    {
//        logger.debug("Searching for student with ID: {}",id);
//        Optional<Student> optionalStudent = studentRepository.findById(id);
//        return optionalStudent.orElseThrow(() -> {
//            logger.warn("Student not found with ID: {}",id);
//            return new StudentNotFoundException("Student Not Found!");
//        });
//    }
public StudentResponseDTO getStudentById(int id)
{
    logger.debug("Searching for student with ID: {}", id);

    Optional<Student> optionalStudent = studentRepository.findById(id);

    Student student = optionalStudent.orElseThrow(() -> {
        logger.warn("Student not found with ID: {}", id);
        return new StudentNotFoundException("Student Not Found!");
    });

    StudentResponseDTO responseDTO = studentMapper.toResponseDTO(student);

    return responseDTO;
}


//    before creating Mapper and DTO's
//    public Student createStudent(Student student)
//    {
//        logger.info("Saving Student to DataBase!");
//        Student savedStudent = studentRepository.save(student);
//        logger.info("Student Saved SuccessFully with ID: {}", savedStudent.getStudentId());
//        return savedStudent;
//    }

    public StudentResponseDTO createStudent(StudentRequestDTO requestDTO)
    {
        Student student = studentMapper.toEntity(requestDTO);
        System.out.println("Saving Student to Database!");
        Student savedStudent = studentRepository.save(student);
        logger.info("Student Saved Successfully with ID: {}", savedStudent.getStudentId());
        StudentResponseDTO responseDTO = studentMapper.toResponseDTO(savedStudent);
        return responseDTO;
    }

//    Before DTO's and Mapper
//    public Student updateStudent(int id, Student updatedStudent)
//    {
//        Student student = studentRepository.findById(id).orElse(null);
//        if(student == null) {
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Student Not Found!");
//        }
//
//        student.setStudentName(updatedStudent.getStudentName());
//        student.setStudentCourse(updatedStudent.getStudentCourse());
//        return studentRepository.save(student);
//    }

    public StudentResponseDTO updateStudent(int id, StudentRequestDTO requestDTO)
    {
        Student student = studentRepository.findById(id).orElse(null);

        if(student == null)
        {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Student Not Found!");
        }

        studentMapper.updateEntity(student, requestDTO);

        Student updatedStudent = studentRepository.save(student);

        StudentResponseDTO responseDTO = studentMapper.toResponseDTO(updatedStudent);

        return responseDTO;
    }

    public void deleteStudent(int id) {

        boolean deleted = studentRepository.existsById(id);
        if(!deleted){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student Not Found!");
        }
        studentRepository.deleteById(id);
    }
}
