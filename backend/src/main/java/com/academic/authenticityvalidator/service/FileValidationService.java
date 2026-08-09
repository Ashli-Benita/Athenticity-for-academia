package com.academic.authenticityvalidator.service;

import com.academic.authenticityvalidator.exception.FileStorageException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.List;

@Service
public class FileValidationService {

    private static final long MAX_FILE_SIZE = 10 * 1024 * 1024; // 10MB
    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList("pdf", "png", "jpg", "jpeg");
    private static final List<String> ALLOWED_MIME_TYPES = Arrays.asList("application/pdf", "image/png", "image/jpeg", "image/jpg");

    public void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new FileStorageException("File is empty or not provided.");
        }

        if (file.getSize() > MAX_FILE_SIZE) {
            throw new FileStorageException("File size exceeds maximum allowed limit of 10MB.");
        }

        String filename = file.getOriginalFilename() != null ? file.getOriginalFilename() : "";
        String extension = getFileExtension(filename);

        if (!ALLOWED_EXTENSIONS.contains(extension.toLowerCase())) {
            throw new FileStorageException("Unsupported file extension: ." + extension + ". Allowed: .pdf, .png, .jpg, .jpeg");
        }

        String contentType = file.getContentType();
        if (contentType != null && !ALLOWED_MIME_TYPES.contains(contentType.toLowerCase()) && !contentType.startsWith("image/")) {
            throw new FileStorageException("Invalid MIME content type: " + contentType);
        }
    }

    private String getFileExtension(String filename) {
        int lastDotIndex = filename.lastIndexOf('.');
        if (lastDotIndex == -1 || lastDotIndex == filename.length() - 1) {
            return "";
        }
        return filename.substring(lastDotIndex + 1);
    }
}
