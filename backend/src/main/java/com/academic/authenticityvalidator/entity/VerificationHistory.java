package com.academic.authenticityvalidator.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "verification_history")
public class VerificationHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "certificate_id")
    private Certificate certificate;

    @Column(name = "status", nullable = false, length = 50)
    private String status;

    @Column(name = "confidence_score", nullable = false)
    private Double confidenceScore;

    @Column(name = "verified_at")
    private LocalDateTime verifiedAt;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    @Column(name = "verifier_name", length = 100)
    private String verifierName;

    @Column(name = "verifier_email", length = 100)
    private String verifierEmail;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    public VerificationHistory() {}

    @PrePersist
    protected void onCreate() {
        if (this.verifiedAt == null) {
            this.verifiedAt = LocalDateTime.now();
        }
        if (this.verifierName == null) {
            this.verifierName = "System Automated OCR";
        }
        if (this.verifierEmail == null) {
            this.verifierEmail = "system@authenticity.val";
        }
        if (this.ipAddress == null) {
            this.ipAddress = "127.0.0.1";
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Certificate getCertificate() { return certificate; }
    public void setCertificate(Certificate certificate) { this.certificate = certificate; }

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

    public String getVerifierEmail() { return verifierEmail; }
    public void setVerifierEmail(String verifierEmail) { this.verifierEmail = verifierEmail; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public static VerificationHistoryBuilder builder() { return new VerificationHistoryBuilder(); }

    public static class VerificationHistoryBuilder {
        private Long id;
        private Certificate certificate;
        private String status;
        private Double confidenceScore;
        private LocalDateTime verifiedAt;
        private String remarks;
        private String verifierName;
        private String verifierEmail;
        private String ipAddress;

        public VerificationHistoryBuilder id(Long id) { this.id = id; return this; }
        public VerificationHistoryBuilder certificate(Certificate certificate) { this.certificate = certificate; return this; }
        public VerificationHistoryBuilder status(String status) { this.status = status; return this; }
        public VerificationHistoryBuilder confidenceScore(Double confidenceScore) { this.confidenceScore = confidenceScore; return this; }
        public VerificationHistoryBuilder verifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; return this; }
        public VerificationHistoryBuilder remarks(String remarks) { this.remarks = remarks; return this; }
        public VerificationHistoryBuilder verifierName(String verifierName) { this.verifierName = verifierName; return this; }
        public VerificationHistoryBuilder verifierEmail(String verifierEmail) { this.verifierEmail = verifierEmail; return this; }
        public VerificationHistoryBuilder ipAddress(String ipAddress) { this.ipAddress = ipAddress; return this; }

        public VerificationHistory build() {
            VerificationHistory history = new VerificationHistory();
            history.setId(this.id);
            history.setCertificate(this.certificate);
            history.setStatus(this.status);
            history.setConfidenceScore(this.confidenceScore);
            history.setVerifiedAt(this.verifiedAt);
            history.setRemarks(this.remarks);
            history.setVerifierName(this.verifierName);
            history.setVerifierEmail(this.verifierEmail);
            history.setIpAddress(this.ipAddress);
            return history;
        }
    }
}
