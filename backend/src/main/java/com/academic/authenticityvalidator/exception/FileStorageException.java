package com.academic.authenticityvalidator.exception;

import org.springframework.http.HttpStatus;

public class FileStorageException extends RuntimeException {
    private final HttpStatus status;

    public FileStorageException(String message) {
        super(message);
        this.status = HttpStatus.BAD_REQUEST;
    }

    public FileStorageException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }

    public FileStorageException(String message, Throwable cause) {
        super(message, cause);
        this.status = HttpStatus.BAD_REQUEST;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
