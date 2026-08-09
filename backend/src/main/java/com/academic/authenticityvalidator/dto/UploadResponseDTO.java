package com.academic.authenticityvalidator.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UploadResponseDTO {

    private String fileName;

    private String message;

    private String filePath;

    private String fileType;

    private Long fileSize;
}
