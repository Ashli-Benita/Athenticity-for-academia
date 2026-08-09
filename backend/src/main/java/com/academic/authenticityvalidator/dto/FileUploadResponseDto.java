package com.academic.authenticityvalidator.dto;

public class FileUploadResponseDto {

    private String fileName;
    private String message;
    private String filePath;
    private String fileType;
    private Long fileSize;

    public FileUploadResponseDto() {}

    public FileUploadResponseDto(String fileName, String message, String filePath, String fileType, Long fileSize) {
        this.fileName = fileName;
        this.message = message;
        this.filePath = filePath;
        this.fileType = fileType;
        this.fileSize = fileSize;
    }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public String getFileType() { return fileType; }
    public void setFileType(String fileType) { this.fileType = fileType; }

    public Long getFileSize() { return fileSize; }
    public void setFileSize(Long fileSize) { this.fileSize = fileSize; }

    public static FileUploadResponseDtoBuilder builder() {
        return new FileUploadResponseDtoBuilder();
    }

    public static class FileUploadResponseDtoBuilder {
        private String fileName;
        private String message;
        private String filePath;
        private String fileType;
        private Long fileSize;

        public FileUploadResponseDtoBuilder fileName(String fileName) { this.fileName = fileName; return this; }
        public FileUploadResponseDtoBuilder message(String message) { this.message = message; return this; }
        public FileUploadResponseDtoBuilder filePath(String filePath) { this.filePath = filePath; return this; }
        public FileUploadResponseDtoBuilder fileType(String fileType) { this.fileType = fileType; return this; }
        public FileUploadResponseDtoBuilder fileSize(Long fileSize) { this.fileSize = fileSize; return this; }

        public FileUploadResponseDto build() {
            return new FileUploadResponseDto(fileName, message, filePath, fileType, fileSize);
        }
    }
}
