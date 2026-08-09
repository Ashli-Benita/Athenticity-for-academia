package com.academic.authenticityvalidator.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public class CertificateDto {

    private Long id;

    @NotBlank(message = "Certificate number is required")
    private String certificateNumber;

    private Long studentId;
    private String studentName;
    private String registerNumber;
    private LocalDate issueDate;
    private String certificateType;
    private String status;

    public CertificateDto() {}

    public CertificateDto(Long id, String certificateNumber, Long studentId, String studentName, String registerNumber, LocalDate issueDate, String certificateType, String status) {
        this.id = id;
        this.certificateNumber = certificateNumber;
        this.studentId = studentId;
        this.studentName = studentName;
        this.registerNumber = registerNumber;
        this.issueDate = issueDate;
        this.certificateType = certificateType;
        this.status = status;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCertificateNumber() { return certificateNumber; }
    public void setCertificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getRegisterNumber() { return registerNumber; }
    public void setRegisterNumber(String registerNumber) { this.registerNumber = registerNumber; }

    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public String getCertificateType() { return certificateType; }
    public void setCertificateType(String certificateType) { this.certificateType = certificateType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public static CertificateDtoBuilder builder() {
        return new CertificateDtoBuilder();
    }

    public static class CertificateDtoBuilder {
        private Long id;
        private String certificateNumber;
        private Long studentId;
        private String studentName;
        private String registerNumber;
        private LocalDate issueDate;
        private String certificateType;
        private String status;

        public CertificateDtoBuilder id(Long id) { this.id = id; return this; }
        public CertificateDtoBuilder certificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; return this; }
        public CertificateDtoBuilder studentId(Long studentId) { this.studentId = studentId; return this; }
        public CertificateDtoBuilder studentName(String studentName) { this.studentName = studentName; return this; }
        public CertificateDtoBuilder registerNumber(String registerNumber) { this.registerNumber = registerNumber; return this; }
        public CertificateDtoBuilder issueDate(LocalDate issueDate) { this.issueDate = issueDate; return this; }
        public CertificateDtoBuilder certificateType(String certificateType) { this.certificateType = certificateType; return this; }
        public CertificateDtoBuilder status(String status) { this.status = status; return this; }

        public CertificateDto build() {
            return new CertificateDto(id, certificateNumber, studentId, studentName, registerNumber, issueDate, certificateType, status);
        }
    }
}
