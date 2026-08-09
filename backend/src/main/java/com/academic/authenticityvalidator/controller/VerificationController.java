package com.academic.authenticityvalidator.controller;

import com.academic.authenticityvalidator.dto.VerificationHistoryDto;
import com.academic.authenticityvalidator.dto.VerificationRequestDto;
import com.academic.authenticityvalidator.dto.VerificationResponseDto;
import com.academic.authenticityvalidator.exception.FileStorageException;
import com.academic.authenticityvalidator.service.HistoryService;
import com.academic.authenticityvalidator.service.VerificationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(originPatterns = {"http://localhost:*", "http://127.0.0.1:*"}, allowCredentials = "true")
public class VerificationController {

    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList("pdf", "docx", "txt", "png", "jpg", "jpeg");
    private static final long MAX_FILE_SIZE_BYTES = 10 * 1024 * 1024; // 10MB

    private final VerificationService verificationService;
    private final HistoryService historyService;

    public VerificationController(VerificationService verificationService, HistoryService historyService) {
        this.verificationService = verificationService;
        this.historyService = historyService;
    }

    @PostMapping(value = "/verify", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<VerificationResponseDto> verifyFile(@RequestParam("file") MultipartFile file) {
        validateFile(file);
        VerificationResponseDto response = verificationService.verifyUploadedCertificate(file);
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/verification/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<VerificationResponseDto> uploadVerificationFile(@RequestParam("file") MultipartFile file) {
        validateFile(file);
        VerificationResponseDto response = verificationService.verifyUploadedCertificate(file);
        return ResponseEntity.ok(response);
    }

    @PostMapping(value = "/verify", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<VerificationResponseDto> verifyData(@RequestBody VerificationRequestDto requestDto) {
        VerificationResponseDto response = verificationService.verifyData(requestDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/verification/status")
    public ResponseEntity<Map<String, String>> getVerificationStatus() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "OK");
        response.put("message", "Verification API is working");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/verification/history")
    public ResponseEntity<List<VerificationHistoryDto>> getVerificationHistory() {
        return ResponseEntity.ok(historyService.getAllHistory());
    }

    @GetMapping("/verification/{id:\\d+}")
    public ResponseEntity<VerificationHistoryDto> getVerificationById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(historyService.getHistoryById(id));
    }

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("File is empty or missing. Please select a valid document.");
        }

        if (file.getSize() > MAX_FILE_SIZE_BYTES) {
            throw new FileStorageException("File size exceeds maximum limit of 10MB.", HttpStatus.PAYLOAD_TOO_LARGE);
        }

        String filename = file.getOriginalFilename();
        if (filename == null || !filename.contains(".")) {
            throw new FileStorageException("Invalid filename or missing extension.", HttpStatus.UNSUPPORTED_MEDIA_TYPE);
        }

        String ext = filename.substring(filename.lastIndexOf(".") + 1).toLowerCase();
        if (!ALLOWED_EXTENSIONS.contains(ext)) {
            throw new FileStorageException("Unsupported file type '." + ext + "'. Supported formats are PDF, DOCX, TXT, PNG, JPG, JPEG.", HttpStatus.UNSUPPORTED_MEDIA_TYPE);
        }
    }
}
