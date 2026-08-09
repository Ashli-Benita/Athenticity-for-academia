package com.academic.authenticityvalidator.controller;

import com.academic.authenticityvalidator.dto.FileUploadResponseDto;
import com.academic.authenticityvalidator.service.FileStorageService;
import com.academic.authenticityvalidator.service.FileValidationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/certificates")
public class CertificateUploadController {

    private final FileStorageService fileStorageService;
    private final FileValidationService fileValidationService;

    public CertificateUploadController(FileStorageService fileStorageService,
                                        FileValidationService fileValidationService) {
        this.fileStorageService = fileStorageService;
        this.fileValidationService = fileValidationService;
    }

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<FileUploadResponseDto> uploadCertificate(@RequestParam("file") MultipartFile file) {
        fileValidationService.validateFile(file);
        FileUploadResponseDto response = fileStorageService.storeCertificate(file);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
