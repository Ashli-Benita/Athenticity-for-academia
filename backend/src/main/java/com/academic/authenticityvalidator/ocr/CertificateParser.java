package com.academic.authenticityvalidator.ocr;

import com.academic.authenticityvalidator.dto.CertificateDataDTO;
import org.springframework.stereotype.Component;

@Component
public class CertificateParser {

    public CertificateDataDTO parseTextToDTO(String rawText) {
        OcrExtractedData data = CertificateParserUtil.parseText(rawText);
        return CertificateDataDTO.builder()
                .studentName(data.getStudentName())
                .registerNumber(data.getRegisterNumber())
                .degree(data.getDegree())
                .department(data.getDepartment())
                .university(data.getUniversity())
                .passingYear(data.getPassingYear())
                .certificateNumber(data.getCertificateNumber())
                .issueDate(data.getIssueDate() != null ? java.time.LocalDate.now() : null)
                .build();
    }
}
