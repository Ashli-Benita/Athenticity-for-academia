package com.academic.authenticityvalidator.service;

import com.academic.authenticityvalidator.dto.VerificationHistoryDto;
import com.academic.authenticityvalidator.entity.VerificationHistory;
import com.academic.authenticityvalidator.exception.ResourceNotFoundException;
import com.academic.authenticityvalidator.repository.VerificationHistoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HistoryService {

    private final VerificationHistoryRepository historyRepository;

    public HistoryService(VerificationHistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    public List<VerificationHistoryDto> getAllHistory() {
        return historyRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public VerificationHistoryDto getHistoryById(Long id) {
        VerificationHistory history = historyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Verification history not found with ID: " + id));
        return mapToDto(history);
    }

    public void deleteHistoryById(Long id) {
        if (!historyRepository.existsById(id)) {
            throw new ResourceNotFoundException("Verification history not found with ID: " + id);
        }
        historyRepository.deleteById(id);
    }

    private VerificationHistoryDto mapToDto(VerificationHistory history) {
        String certNum = history.getCertificate() != null ? history.getCertificate().getCertificateNumber() : "N/A";
        String studentName = (history.getCertificate() != null && history.getCertificate().getStudent() != null)
                ? history.getCertificate().getStudent().getStudentName() : "N/A";
        String regNum = (history.getCertificate() != null && history.getCertificate().getStudent() != null)
                ? history.getCertificate().getStudent().getRegisterNumber() : "N/A";

        return VerificationHistoryDto.builder()
                .id(history.getId())
                .certificateId(history.getCertificate() != null ? history.getCertificate().getId() : null)
                .certificateNumber(certNum)
                .studentName(studentName)
                .registerNumber(regNum)
                .status(history.getStatus())
                .confidenceScore(history.getConfidenceScore())
                .verifiedAt(history.getVerifiedAt())
                .remarks(history.getRemarks())
                .verifierName(history.getVerifierName())
                .build();
    }
}
