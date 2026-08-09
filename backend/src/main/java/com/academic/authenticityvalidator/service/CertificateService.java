package com.academic.authenticityvalidator.service;

import com.academic.authenticityvalidator.dto.CertificateDto;
import com.academic.authenticityvalidator.entity.Certificate;
import com.academic.authenticityvalidator.exception.ResourceNotFoundException;
import com.academic.authenticityvalidator.repository.CertificateRepository;
import org.springframework.stereotype.Service;

@Service
public class CertificateService {

    private final CertificateRepository certificateRepository;

    public CertificateService(CertificateRepository certificateRepository) {
        this.certificateRepository = certificateRepository;
    }

    public CertificateDto getCertificateById(Long id) {
        Certificate cert = certificateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Certificate not found with ID: " + id));

        return CertificateDto.builder()
                .id(cert.getId())
                .certificateNumber(cert.getCertificateNumber())
                .studentId(cert.getStudent() != null ? cert.getStudent().getId() : null)
                .studentName(cert.getStudent() != null ? cert.getStudent().getStudentName() : null)
                .registerNumber(cert.getStudent() != null ? cert.getStudent().getRegisterNumber() : null)
                .issueDate(cert.getIssueDate())
                .certificateType(cert.getCertificateType())
                .status(cert.getStatus())
                .build();
    }
}
