package com.project1.sms_backend.mapper;

import com.project1.sms_backend.dto.StudentDto;
import com.project1.sms_backend.entity.Student;
import com.project1.sms_backend.repository.StudentRepository;

public class StudentMapper {

    public static StudentDto mapToStudentDto(Student student){
        return new StudentDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getEmail()
        );
    }

    public static Student mapToStudent(StudentDto studentDto){
        return new Student(
                studentDto.getId(),
                studentDto.getFirstName(),
                studentDto.getLastName(),
                studentDto.getEmail()
        );
    }
}
