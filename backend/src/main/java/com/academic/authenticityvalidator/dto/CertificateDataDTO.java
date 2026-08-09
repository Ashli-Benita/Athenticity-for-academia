package com.academic.authenticityvalidator.dto;

import java.time.LocalDate;

public class CertificateDataDTO {

    private String studentName;
    private String registerNumber;
    private String degree;
    private String department;
    private String university;
    private Integer passingYear;
    private String certificateNumber;
    private LocalDate issueDate;

    public CertificateDataDTO() {}

    public CertificateDataDTO(String studentName, String registerNumber, String degree, String department, String university, Integer passingYear, String certificateNumber, LocalDate issueDate) {
        this.studentName = studentName;
        this.registerNumber = registerNumber;
        this.degree = degree;
        this.department = department;
        this.university = university;
        this.passingYear = passingYear;
        this.certificateNumber = certificateNumber;
        this.issueDate = issueDate;
    }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getRegisterNumber() { return registerNumber; }
    public void setRegisterNumber(String registerNumber) { this.registerNumber = registerNumber; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }

    public Integer getPassingYear() { return passingYear; }
    public void setPassingYear(Integer passingYear) { this.passingYear = passingYear; }

    public String getCertificateNumber() { return certificateNumber; }
    public void setCertificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; }

    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public static CertificateDataDTOBuilder builder() {
        return new CertificateDataDTOBuilder();
    }

    public static class CertificateDataDTOBuilder {
        private String studentName;
        private String registerNumber;
        private String degree;
        private String department;
        private String university;
        private Integer passingYear;
        private String certificateNumber;
        private LocalDate issueDate;

        public CertificateDataDTOBuilder studentName(String studentName) { this.studentName = studentName; return this; }
        public CertificateDataDTOBuilder registerNumber(String registerNumber) { this.registerNumber = registerNumber; return this; }
        public CertificateDataDTOBuilder degree(String degree) { this.degree = degree; return this; }
        public CertificateDataDTOBuilder department(String department) { this.department = department; return this; }
        public CertificateDataDTOBuilder university(String university) { this.university = university; return this; }
        public CertificateDataDTOBuilder passingYear(Integer passingYear) { this.passingYear = passingYear; return this; }
        public CertificateDataDTOBuilder certificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; return this; }
        public CertificateDataDTOBuilder issueDate(LocalDate issueDate) { this.issueDate = issueDate; return this; }

        public CertificateDataDTO build() {
            return new CertificateDataDTO(studentName, registerNumber, degree, department, university, passingYear, certificateNumber, issueDate);
        }
    }
}
