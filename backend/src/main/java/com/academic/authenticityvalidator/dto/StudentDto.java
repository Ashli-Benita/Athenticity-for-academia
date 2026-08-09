package com.academic.authenticityvalidator.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class StudentDto {

    private Long id;

    @NotBlank(message = "Student name is required")
    private String studentName;

    @NotBlank(message = "Register number is required")
    private String registerNumber;

    @NotBlank(message = "Department is required")
    private String department;

    @NotBlank(message = "Degree is required")
    private String degree;

    @NotBlank(message = "University is required")
    private String university;

    @NotNull(message = "Passing year is required")
    private Integer passingYear;

    @Email(message = "Invalid email address format")
    private String email;

    private String phone;

    public StudentDto() {}

    public StudentDto(Long id, String studentName, String registerNumber, String department, String degree, String university, Integer passingYear, String email, String phone) {
        this.id = id;
        this.studentName = studentName;
        this.registerNumber = registerNumber;
        this.department = department;
        this.degree = degree;
        this.university = university;
        this.passingYear = passingYear;
        this.email = email;
        this.phone = phone;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getRegisterNumber() { return registerNumber; }
    public void setRegisterNumber(String registerNumber) { this.registerNumber = registerNumber; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }

    public Integer getPassingYear() { return passingYear; }
    public void setPassingYear(Integer passingYear) { this.passingYear = passingYear; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public static StudentDtoBuilder builder() {
        return new StudentDtoBuilder();
    }

    public static class StudentDtoBuilder {
        private Long id;
        private String studentName;
        private String registerNumber;
        private String department;
        private String degree;
        private String university;
        private Integer passingYear;
        private String email;
        private String phone;

        public StudentDtoBuilder id(Long id) { this.id = id; return this; }
        public StudentDtoBuilder studentName(String studentName) { this.studentName = studentName; return this; }
        public StudentDtoBuilder registerNumber(String registerNumber) { this.registerNumber = registerNumber; return this; }
        public StudentDtoBuilder department(String department) { this.department = department; return this; }
        public StudentDtoBuilder degree(String degree) { this.degree = degree; return this; }
        public StudentDtoBuilder university(String university) { this.university = university; return this; }
        public StudentDtoBuilder passingYear(Integer passingYear) { this.passingYear = passingYear; return this; }
        public StudentDtoBuilder email(String email) { this.email = email; return this; }
        public StudentDtoBuilder phone(String phone) { this.phone = phone; return this; }

        public StudentDto build() {
            return new StudentDto(id, studentName, registerNumber, department, degree, university, passingYear, email, phone);
        }
    }
}
