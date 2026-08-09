package com.academic.authenticityvalidator.service;

import com.academic.authenticityvalidator.dto.StudentDto;
import com.academic.authenticityvalidator.entity.Student;
import com.academic.authenticityvalidator.exception.ResourceNotFoundException;
import com.academic.authenticityvalidator.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public StudentDto getStudentByRegisterNumber(String registerNumber) {
        Student student = studentRepository.findByRegisterNumber(registerNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with register number: " + registerNumber));

        return StudentDto.builder()
                .id(student.getId())
                .studentName(student.getStudentName())
                .registerNumber(student.getRegisterNumber())
                .department(student.getDepartment())
                .degree(student.getDegree())
                .university(student.getUniversity())
                .passingYear(student.getPassingYear())
                .email(student.getEmail())
                .phone(student.getPhone())
                .build();
    }
}
