package com.project1.sms_backend.controller;

import com.project1.sms_backend.dto.StudentDto;
import com.project1.sms_backend.entity.Student;
import com.project1.sms_backend.exception.ResourceNotFoundException;
import com.project1.sms_backend.service.StudentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@AllArgsConstructor
public class StudentController {

    private StudentService studentService;

    //build add student REST API
    @PostMapping
    public ResponseEntity<StudentDto> createStudent(@Valid @RequestBody StudentDto studentDto){
        StudentDto savedStudent = studentService.createStudent(studentDto);
        return new ResponseEntity<StudentDto>(savedStudent, HttpStatus.CREATED);
    }

    //build get student REST API
    @GetMapping("{id}")
    public ResponseEntity<StudentDto> getStudentByID(@PathVariable("id") Long studentId){
        StudentDto studentDto = studentService.getStudentById(studentId);
        return ResponseEntity.ok(studentDto);
    }

    //build get all students REST API
    @GetMapping
    // return students by firstname sorted or lastname sorted
    public ResponseEntity<List<StudentDto>> getAllStudents(@RequestParam(required = false, defaultValue = "firstName") String sort){
        List<StudentDto> students = studentService.getAllStudents();
        if (sort.equals("firstName")){
            Collections.sort(students,((s1, s2) -> s1.getFirstName().compareTo(s2.getFirstName())));
        }else if (sort.equals("lastName")){
            Collections.sort(students,((s1, s2) -> s1.getLastName().compareTo(s2.getLastName())));
        }
        return ResponseEntity.ok(students);
    }

    //build update student REST API
    @PutMapping("{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable("id") Long studentId, @RequestBody StudentDto updatedStudent){
        StudentDto studentDto = studentService.updateStudent(studentId, updatedStudent);
        return ResponseEntity.ok(studentDto);
    }

    //build delete student REST API
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable("id") Long studentId){
        studentService.deleteStudent(studentId);
        return ResponseEntity.ok("Student deleted successfully");
    }

    // handler1: handle in the same controller class
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> exceptionHandlerResourceNotFoundException(Exception ex){
        System.out.println(">>> StudentController @ExceptionHandler FIRED");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }


}
