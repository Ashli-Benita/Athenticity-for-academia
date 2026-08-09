package com.academic.authenticityvalidator.dto;

import java.time.LocalDateTime;

public class VerificationHistoryDto {
    private Long id;
    private Long certificateId;
    private String certificateNumber;
    private String studentName;
    private String registerNumber;
    private String status;
    private Double confidenceScore;
    private LocalDateTime verifiedAt;
    private String remarks;
    private String verifierName;

    public VerificationHistoryDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getCertificateId() { return certificateId; }
    public void setCertificateId(Long certificateId) { this.certificateId = certificateId; }

    public String getCertificateNumber() { return certificateNumber; }
    public void setCertificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getRegisterNumber() { return registerNumber; }
    public void setRegisterNumber(String registerNumber) { this.registerNumber = registerNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getConfidenceScore() { return confidenceScore; }
    public void setConfidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; }

    public LocalDateTime getVerifiedAt() { return verifiedAt; }
    public void setVerifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public String getVerifierName() { return verifierName; }
    public void setVerifierName(String verifierName) { this.verifierName = verifierName; }

    public static VerificationHistoryDtoBuilder builder() { return new VerificationHistoryDtoBuilder(); }

    public static class VerificationHistoryDtoBuilder {
        private Long id;
        private Long certificateId;
        private String certificateNumber;
        private String studentName;
        private String registerNumber;
        private String status;
        private Double confidenceScore;
        private LocalDateTime verifiedAt;
        private String remarks;
        private String verifierName;

        public VerificationHistoryDtoBuilder id(Long id) { this.id = id; return this; }
        public VerificationHistoryDtoBuilder certificateId(Long certificateId) { this.certificateId = certificateId; return this; }
        public VerificationHistoryDtoBuilder certificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; return this; }
        public VerificationHistoryDtoBuilder studentName(String studentName) { this.studentName = studentName; return this; }
        public VerificationHistoryDtoBuilder registerNumber(String registerNumber) { this.registerNumber = registerNumber; return this; }
        public VerificationHistoryDtoBuilder status(String status) { this.status = status; return this; }
        public VerificationHistoryDtoBuilder confidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; return this; }
        public VerificationHistoryDtoBuilder verifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; return this; }
        public VerificationHistoryDtoBuilder remarks(String remarks) { this.remarks = remarks; return this; }
        public VerificationHistoryDtoBuilder verifierName(String verifierName) { this.verifierName = verifierName; return this; }

        public VerificationHistoryDto build() {
            VerificationHistoryDto dto = new VerificationHistoryDto();
            dto.setId(this.id);
            dto.setCertificateId(this.certificateId);
            dto.setCertificateNumber(this.certificateNumber);
            dto.setStudentName(this.studentName);
            dto.setRegisterNumber(this.registerNumber);
            dto.setStatus(this.status);
            dto.setConfidenceScore(this.confidenceScore);
            dto.setVerifiedAt(this.verifiedAt);
            dto.setRemarks(this.remarks);
            dto.setVerifierName(this.verifierName);
            return dto;
        }
    }
}
