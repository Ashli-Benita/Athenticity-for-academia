package com.academic.authenticityvalidator.controller;

import com.academic.authenticityvalidator.dto.FileUploadResponseDto;
import com.academic.authenticityvalidator.service.FileStorageService;
import com.academic.authenticityvalidator.service.FileValidationService;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockMultipartFile;

import static org.junit.jupiter.api.Assertions.*;

class CertificateUploadControllerTest {

    @Test
    void testUploadCertificateSuccess() {
        FileStorageService storageService = new FileStorageService("target/test-uploads");
        FileValidationService validationService = new FileValidationService();
        CertificateUploadController controller = new CertificateUploadController(storageService, validationService);

        MockMultipartFile file = new MockMultipartFile(
                "file",
                "test-degree.pdf",
                "application/pdf",
                "Mock PDF Content".getBytes()
        );

        ResponseEntity<FileUploadResponseDto> response = controller.uploadCertificate(file);

        assertNotNull(response);
        assertEquals(201, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().getFileName().contains("test-degree.pdf"));
    }
}
