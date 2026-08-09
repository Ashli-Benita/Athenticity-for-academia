package com.academic.authenticityvalidator.service;

import com.academic.authenticityvalidator.dto.VerificationRequestDto;
import com.academic.authenticityvalidator.dto.VerificationResponseDto;
import com.academic.authenticityvalidator.entity.Student;
import com.academic.authenticityvalidator.ocr.OcrService;
import com.academic.authenticityvalidator.repository.CertificateRepository;
import com.academic.authenticityvalidator.repository.StudentRepository;
import com.academic.authenticityvalidator.repository.VerificationHistoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class VerificationServiceTest {

    private StudentRepository studentRepository;
    private CertificateRepository certificateRepository;
    private VerificationHistoryRepository historyRepository;
    private FileStorageService fileStorageService;
    private OcrService ocrService;

    private VerificationService verificationService;

    @BeforeEach
    void setUp() {
        studentRepository = new DummyStudentRepository();
        certificateRepository = new DummyCertificateRepository();
        historyRepository = new DummyHistoryRepository();
        fileStorageService = new FileStorageService("target/test-uploads");
        ocrService = new OcrService();

        verificationService = new VerificationService(
                studentRepository,
                certificateRepository,
                historyRepository,
                fileStorageService,
                ocrService
        );
    }

    @Test
    void testVerifyDataWhenStudentNotFound() {
        VerificationRequestDto request = VerificationRequestDto.builder()
                .registerNumber("UNKNOWN-000")
                .build();

        VerificationResponseDto response = verificationService.verifyData(request);

        assertNotNull(response);
        assertEquals("NOT_VERIFIED", response.getStatus());
        assertEquals(0.0, response.getConfidenceScore());
    }

    @Test
    void testVerifyDataWhenStudentFoundAndMatches() {
        VerificationRequestDto request = VerificationRequestDto.builder()
                .studentName("John Doe")
                .registerNumber("REG-2024-001")
                .department("Computer Science and Engineering")
                .degree("Bachelor of Engineering")
                .university("Anna University")
                .passingYear(2024)
                .build();

        VerificationResponseDto response = verificationService.verifyData(request);

        assertNotNull(response);
        assertEquals("VERIFIED", response.getStatus());
        assertEquals(100.0, response.getConfidenceScore());
        assertNotNull(response.getMessage());
    }

    @Test
    void testVerifyDataWhenPartialMatchNeedsManualReview() {
        VerificationRequestDto request = VerificationRequestDto.builder()
                .studentName("John Doe")
                .registerNumber("REG-2024-001")
                .department("Wrong Department")
                .degree("Wrong Degree")
                .university("Wrong University")
                .passingYear(1999)
                .build();

        VerificationResponseDto response = verificationService.verifyData(request);

        assertNotNull(response);
        assertEquals("NEEDS_MANUAL_REVIEW", response.getStatus());
        assertTrue(response.getConfidenceScore() >= 40.0 && response.getConfidenceScore() < 80.0);
    }

    // Dummy repositories for pure unit test execution without ByteBuddy inline reflection
    private static class DummyStudentRepository extends com.academic.authenticityvalidator.repository.StudentRepositoryAdapter {
        @Override
        public Optional<Student> findByRegisterNumber(String regNum) {
            if ("REG-2024-001".equalsIgnoreCase(regNum)) {
                Student s = Student.builder()
                        .id(1L)
                        .studentName("John Doe")
                        .registerNumber("REG-2024-001")
                        .department("Computer Science and Engineering")
                        .degree("Bachelor of Engineering")
                        .university("Anna University")
                        .passingYear(2024)
                        .build();
                return Optional.of(s);
            }
            return Optional.empty();
        }
    }

    private static class DummyCertificateRepository extends com.academic.authenticityvalidator.repository.CertificateRepositoryAdapter {}
    private static class DummyHistoryRepository extends com.academic.authenticityvalidator.repository.VerificationHistoryRepositoryAdapter {}
}
