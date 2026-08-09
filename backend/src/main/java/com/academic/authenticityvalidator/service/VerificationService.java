package com.academic.authenticityvalidator.service;

import com.academic.authenticityvalidator.dto.*;
import com.academic.authenticityvalidator.entity.Certificate;
import com.academic.authenticityvalidator.entity.Student;
import com.academic.authenticityvalidator.entity.VerificationHistory;
import com.academic.authenticityvalidator.ocr.OcrExtractedData;
import com.academic.authenticityvalidator.ocr.OcrService;
import com.academic.authenticityvalidator.repository.CertificateRepository;
import com.academic.authenticityvalidator.repository.StudentRepository;
import com.academic.authenticityvalidator.repository.VerificationHistoryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class VerificationService {

    private static final Logger log = LoggerFactory.getLogger(VerificationService.class);

    private final StudentRepository studentRepository;
    private final CertificateRepository certificateRepository;
    private final VerificationHistoryRepository historyRepository;
    private final FileStorageService fileStorageService;
    private final OcrService ocrService;

    public VerificationService(StudentRepository studentRepository,
                               CertificateRepository certificateRepository,
                               VerificationHistoryRepository historyRepository,
                               FileStorageService fileStorageService,
                               OcrService ocrService) {
        this.studentRepository = studentRepository;
        this.certificateRepository = certificateRepository;
        this.historyRepository = historyRepository;
        this.fileStorageService = fileStorageService;
        this.ocrService = ocrService;
    }

    @Transactional
    public VerificationResponseDto verifyUploadedCertificate(MultipartFile file) {
        String originalFilename = file != null ? file.getOriginalFilename() : "document.pdf";
        log.info("Received file: {}", originalFilename);
        log.info("Starting verification...");
        
        // 1. Store uploaded file
        FileUploadResponseDto uploadResponse = fileStorageService.storeCertificate(file);

        // 2. Perform OCR & text extraction
        OcrExtractedData ocrData = ocrService.processFile(file);
        log.info("Text extraction completed");

        // 3. Build verification request DTO with normalized fields
        VerificationRequestDto requestDto = VerificationRequestDto.builder()
                .studentName(normalizeText(ocrData.getStudentName()))
                .registerNumber(normalizeText(ocrData.getRegisterNumber()))
                .degree(normalizeText(ocrData.getDegree()))
                .department(normalizeText(ocrData.getDepartment()))
                .university(normalizeText(ocrData.getUniversity()))
                .passingYear(ocrData.getPassingYear())
                .certificateNumber(normalizeText(ocrData.getCertificateNumber()))
                .filePath(uploadResponse.getFilePath())
                .build();

        // 4. Verify against trusted database records
        VerificationResponseDto response = processVerification(requestDto, ocrData);
        response.setFileName(originalFilename);

        log.info("Validation completed");
        log.info("Result: {}", response.getStatus());

        return response;
    }

    @Transactional
    public VerificationResponseDto verifyData(VerificationRequestDto requestDto) {
        log.info("Starting data verification...");
        OcrExtractedData ocrData = OcrExtractedData.builder()
                .studentName(normalizeText(requestDto.getStudentName()))
                .registerNumber(normalizeText(requestDto.getRegisterNumber()))
                .degree(normalizeText(requestDto.getDegree()))
                .department(normalizeText(requestDto.getDepartment()))
                .university(normalizeText(requestDto.getUniversity()))
                .passingYear(requestDto.getPassingYear())
                .certificateNumber(normalizeText(requestDto.getCertificateNumber()))
                .build();

        VerificationResponseDto response = processVerification(requestDto, ocrData);
        log.info("Validation completed");
        log.info("Result: {}", response.getStatus());
        return response;
    }

    private VerificationResponseDto processVerification(VerificationRequestDto request, OcrExtractedData ocrData) {
        String regNum = normalizeText(request.getRegisterNumber());
        String certNum = normalizeText(request.getCertificateNumber());
        String name = normalizeText(request.getStudentName());

        Optional<Student> studentOpt = Optional.empty();

        if (regNum != null && !regNum.isEmpty()) {
            studentOpt = studentRepository.findByRegisterNumber(regNum);
        }

        if (studentOpt.isEmpty() && certNum != null && !certNum.isEmpty()) {
            Optional<Certificate> certOpt = certificateRepository.findByCertificateNumber(certNum);
            if (certOpt.isPresent()) {
                studentOpt = Optional.ofNullable(certOpt.get().getStudent());
            }
        }

        if (studentOpt.isEmpty() && name != null && !name.isEmpty()) {
            // Search by student name if register/cert number was missed by OCR
            studentOpt = studentRepository.findAll().stream()
                    .filter(s -> isSimilar(name, s.getStudentName()))
                    .findFirst();
        }

        if (studentOpt.isEmpty()) {
            // Student record not found in sample database -> NOT_VERIFIED / INVALID
            String status = "NOT_VERIFIED";
            Boolean isValid = false;
            String msg = "Academic document is invalid";
            String remarks = "No matching student or certificate record found in trusted database.";

            VerificationHistory history = VerificationHistory.builder()
                    .status(status)
                    .confidenceScore(0.0)
                    .remarks(remarks)
                    .verifiedAt(LocalDateTime.now())
                    .build();
            historyRepository.save(history);

            return VerificationResponseDto.builder()
                    .status(status)
                    .valid(isValid)
                    .message(msg)
                    .confidenceScore(0.0)
                    .verifiedAt(LocalDateTime.now())
                    .remarks(remarks)
                    .extractedData(ocrData)
                    .build();
        }

        Student student = studentOpt.get();
        double matchPoints = 0.0;
        double totalPoints = 100.0;
        StringBuilder remarks = new StringBuilder();

        // 1. Student Name (Weight: 25 points)
        if (isSimilar(request.getStudentName(), student.getStudentName())) {
            matchPoints += 25.0;
            remarks.append("Student Name matched. ");
        } else {
            remarks.append("Student Name mismatch. ");
        }

        // 2. Register Number (Weight: 25 points)
        if (regNum != null && isSimilar(regNum, student.getRegisterNumber())) {
            matchPoints += 25.0;
            remarks.append("Register Number matched. ");
        } else {
            remarks.append("Register Number mismatch. ");
        }

        // 3. Department (Weight: 15 points)
        if (isSimilar(request.getDepartment(), student.getDepartment())) {
            matchPoints += 15.0;
            remarks.append("Department matched. ");
        } else {
            remarks.append("Department mismatch. ");
        }

        // 4. Degree (Weight: 15 points)
        if (isSimilar(request.getDegree(), student.getDegree())) {
            matchPoints += 15.0;
            remarks.append("Degree matched. ");
        } else {
            remarks.append("Degree mismatch. ");
        }

        // 5. University (Weight: 10 points)
        if (isSimilar(request.getUniversity(), student.getUniversity())) {
            matchPoints += 10.0;
            remarks.append("University matched. ");
        } else {
            remarks.append("University mismatch. ");
        }

        // 6. Passing Year (Weight: 10 points)
        if (request.getPassingYear() != null && request.getPassingYear().equals(student.getPassingYear())) {
            matchPoints += 10.0;
            remarks.append("Passing Year matched.");
        } else {
            remarks.append("Passing Year mismatch.");
        }

        double confidenceScore = (matchPoints / totalPoints) * 100.0;
        String status;
        Boolean isValid;
        String message;

        if (confidenceScore >= 80.0) {
            status = "VERIFIED";
            isValid = true;
            message = "Academic document is valid";
        } else if (confidenceScore >= 40.0) {
            status = "NEEDS_MANUAL_REVIEW";
            isValid = false;
            message = "Verification requires manual review due to low extraction confidence or field mismatch";
        } else {
            status = "NOT_VERIFIED";
            isValid = false;
            message = "Academic document is invalid";
        }

        Certificate matchedCert = (student.getCertificates() != null && !student.getCertificates().isEmpty())
                ? student.getCertificates().get(0) : null;

        VerificationHistory history = VerificationHistory.builder()
                .certificate(matchedCert)
                .status(status)
                .confidenceScore(confidenceScore)
                .remarks(remarks.toString())
                .verifiedAt(LocalDateTime.now())
                .build();
        historyRepository.save(history);

        StudentDto studentDto = StudentDto.builder()
                .id(student.getId())
                .studentName(student.getStudentName())
                .registerNumber(student.getRegisterNumber())
                .department(student.getDepartment())
                .degree(student.getDegree())
                .university(student.getUniversity())
                .passingYear(student.getPassingYear())
                .email(student.getEmail())
                .phone(student.getPhone())
                .build();

        CertificateDto certDto = null;
        if (matchedCert != null) {
            certDto = CertificateDto.builder()
                    .id(matchedCert.getId())
                    .certificateNumber(matchedCert.getCertificateNumber())
                    .studentId(student.getId())
                    .studentName(student.getStudentName())
                    .registerNumber(student.getRegisterNumber())
                    .issueDate(matchedCert.getIssueDate())
                    .certificateType(matchedCert.getCertificateType())
                    .status(matchedCert.getStatus())
                    .build();
        }

        return VerificationResponseDto.builder()
                .status(status)
                .valid(isValid)
                .message(message)
                .confidenceScore(confidenceScore)
                .verifiedAt(LocalDateTime.now())
                .remarks(remarks.toString())
                .studentName(student.getStudentName())
                .certificateNumber(matchedCert != null ? matchedCert.getCertificateNumber() : null)
                .matchedStudent(studentDto)
                .matchedCertificate(certDto)
                .extractedData(ocrData)
                .build();
    }

    private String normalizeText(String text) {
        if (text == null) return null;
        String trimmed = text.trim();
        if (trimmed.isEmpty()) return null;
        return trimmed.replaceAll("\\s+", " ");
    }

    private boolean isSimilar(String str1, String str2) {
        if (str1 == null || str2 == null) return false;
        String s1 = str1.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String s2 = str2.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        if (s1.isEmpty() || s2.isEmpty()) return false;
        return s1.contains(s2) || s2.contains(s1);
    }
}
