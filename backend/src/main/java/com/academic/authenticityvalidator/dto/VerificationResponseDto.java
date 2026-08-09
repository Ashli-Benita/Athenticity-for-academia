package com.academic.authenticityvalidator.dto;

import com.academic.authenticityvalidator.ocr.OcrExtractedData;
import java.time.LocalDateTime;

public class VerificationResponseDto {

    private String status;
    private Boolean valid;
    private String fileName;
    private String message;
    private Double confidenceScore;
    private LocalDateTime verifiedAt;
    private String remarks;
    private String studentName;
    private String certificateNumber;
    private StudentDto matchedStudent;
    private CertificateDto matchedCertificate;
    private OcrExtractedData extractedData;

    public VerificationResponseDto() {}

    public VerificationResponseDto(String status, Boolean valid, String fileName, String message, Double confidenceScore, LocalDateTime verifiedAt, String remarks, String studentName, String certificateNumber, StudentDto matchedStudent, CertificateDto matchedCertificate, OcrExtractedData extractedData) {
        this.status = status;
        this.valid = valid;
        this.fileName = fileName;
        this.message = message;
        this.confidenceScore = confidenceScore;
        this.verifiedAt = verifiedAt;
        this.remarks = remarks;
        this.studentName = studentName;
        this.certificateNumber = certificateNumber;
        this.matchedStudent = matchedStudent;
        this.matchedCertificate = matchedCertificate;
        this.extractedData = extractedData;
    }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Boolean getValid() { return valid; }
    public void setValid(Boolean valid) { this.valid = valid; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Double getConfidenceScore() { return confidenceScore; }
    public void setConfidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; }

    public LocalDateTime getVerifiedAt() { return verifiedAt; }
    public void setVerifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getCertificateNumber() { return certificateNumber; }
    public void setCertificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; }

    public StudentDto getMatchedStudent() { return matchedStudent; }
    public void setMatchedStudent(StudentDto matchedStudent) { this.matchedStudent = matchedStudent; }

    public CertificateDto getMatchedCertificate() { return matchedCertificate; }
    public void setMatchedCertificate(CertificateDto matchedCertificate) { this.matchedCertificate = matchedCertificate; }

    public OcrExtractedData getExtractedData() { return extractedData; }
    public void setExtractedData(OcrExtractedData extractedData) { this.extractedData = extractedData; }

    public static VerificationResponseDtoBuilder builder() {
        return new VerificationResponseDtoBuilder();
    }

    public static class VerificationResponseDtoBuilder {
        private String status;
        private Boolean valid;
        private String fileName;
        private String message;
        private Double confidenceScore;
        private LocalDateTime verifiedAt;
        private String remarks;
        private String studentName;
        private String certificateNumber;
        private StudentDto matchedStudent;
        private CertificateDto matchedCertificate;
        private OcrExtractedData extractedData;

        public VerificationResponseDtoBuilder status(String status) { this.status = status; return this; }
        public VerificationResponseDtoBuilder valid(Boolean valid) { this.valid = valid; return this; }
        public VerificationResponseDtoBuilder fileName(String fileName) { this.fileName = fileName; return this; }
        public VerificationResponseDtoBuilder message(String message) { this.message = message; return this; }
        public VerificationResponseDtoBuilder confidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; return this; }
        public VerificationResponseDtoBuilder verifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; return this; }
        public VerificationResponseDtoBuilder remarks(String remarks) { this.remarks = remarks; return this; }
        public VerificationResponseDtoBuilder studentName(String studentName) { this.studentName = studentName; return this; }
        public VerificationResponseDtoBuilder certificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; return this; }
        public VerificationResponseDtoBuilder matchedStudent(StudentDto matchedStudent) { this.matchedStudent = matchedStudent; return this; }
        public VerificationResponseDtoBuilder matchedCertificate(CertificateDto matchedCertificate) { this.matchedCertificate = matchedCertificate; return this; }
        public VerificationResponseDtoBuilder extractedData(OcrExtractedData extractedData) { this.extractedData = extractedData; return this; }

        public VerificationResponseDto build() {
            return new VerificationResponseDto(status, valid, fileName, message, confidenceScore, verifiedAt, remarks, studentName, certificateNumber, matchedStudent, matchedCertificate, extractedData);
        }
    }
}
