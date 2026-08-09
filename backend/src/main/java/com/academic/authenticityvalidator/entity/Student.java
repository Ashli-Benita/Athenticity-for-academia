package com.academic.authenticityvalidator.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "students")
public class Student extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Student name is required")
    @Column(name = "student_name", nullable = false, length = 100)
    private String studentName;

    @NotBlank(message = "Register number is required")
    @Column(name = "register_number", nullable = false, unique = true, length = 50)
    private String registerNumber;

    @NotBlank(message = "Department is required")
    @Column(name = "department", nullable = false, length = 100)
    private String department;

    @NotBlank(message = "Degree is required")
    @Column(name = "degree", nullable = false, length = 100)
    private String degree;

    @NotBlank(message = "University is required")
    @Column(name = "university", nullable = false, length = 150)
    private String university;

    @Column(name = "passing_year", nullable = false)
    private Integer passingYear;

    @Email(message = "Email should be valid")
    @Column(name = "email", unique = true, length = 100)
    private String email;

    @Column(name = "phone", length = 20)
    private String phone;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Certificate> certificates = new ArrayList<>();

    public Student() {}

    public Student(Long id, String studentName, String registerNumber, String department, String degree, String university, Integer passingYear, String email, String phone) {
        this.id = id;
        this.studentName = studentName;
        this.registerNumber = registerNumber;
        this.department = department;
        this.degree = degree;
        this.university = university;
        this.passingYear = passingYear;
        this.email = email;
        this.phone = phone;
        this.certificates = new ArrayList<>();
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

    public List<Certificate> getCertificates() { return certificates; }
    public void setCertificates(List<Certificate> certificates) { this.certificates = certificates; }

    public static StudentBuilder builder() { return new StudentBuilder(); }

    public static class StudentBuilder {
        private Long id;
        private String studentName;
        private String registerNumber;
        private String department;
        private String degree;
        private String university;
        private Integer passingYear;
        private String email;
        private String phone;

        public StudentBuilder id(Long id) { this.id = id; return this; }
        public StudentBuilder studentName(String studentName) { this.studentName = studentName; return this; }
        public StudentBuilder registerNumber(String registerNumber) { this.registerNumber = registerNumber; return this; }
        public StudentBuilder department(String department) { this.department = department; return this; }
        public StudentBuilder degree(String degree) { this.degree = degree; return this; }
        public StudentBuilder university(String university) { this.university = university; return this; }
        public StudentBuilder passingYear(Integer passingYear) { this.passingYear = passingYear; return this; }
        public StudentBuilder email(String email) { this.email = email; return this; }
        public StudentBuilder phone(String phone) { this.phone = phone; return this; }

        public Student build() {
            Student s = new Student();
            s.setId(this.id);
            s.setStudentName(this.studentName);
            s.setRegisterNumber(this.registerNumber);
            s.setDepartment(this.department);
            s.setDegree(this.degree);
            s.setUniversity(this.university);
            s.setPassingYear(this.passingYear);
            s.setEmail(this.email);
            s.setPhone(this.phone);
            return s;
        }
    }
}
