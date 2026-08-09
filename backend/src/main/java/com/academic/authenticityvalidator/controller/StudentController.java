package com.academic.authenticityvalidator.controller;

import com.academic.authenticityvalidator.dto.StudentDto;
import com.academic.authenticityvalidator.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/{registerNumber}")
    public ResponseEntity<StudentDto> getStudentByRegisterNumber(@PathVariable("registerNumber") String registerNumber) {
        return ResponseEntity.ok(studentService.getStudentByRegisterNumber(registerNumber));
    }
}
