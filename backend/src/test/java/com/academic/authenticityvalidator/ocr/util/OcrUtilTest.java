package com.academic.authenticityvalidator.ocr.util;

import com.academic.authenticityvalidator.ocr.CertificateParserUtil;
import com.academic.authenticityvalidator.ocr.OcrExtractedData;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class OcrUtilTest {

    @Test
    void testParseTextExtractsFieldsSuccessfully() {
        String sampleText = """
                ANNA UNIVERSITY - DEGREE CERTIFICATE
                This is to certify that Aarav Sharma bearing Register No: REG-2024-001
                has completed Bachelor of Engineering in Computer Science and Engineering
                in the Year 2024.
                Certificate No: CERT-AU-2024-001
                Issue Date: 2024-06-15
                """;

        OcrExtractedData data = CertificateParserUtil.parseText(sampleText);

        assertNotNull(data);
        assertEquals("REG-2024-001", data.getRegisterNumber());
        assertEquals("CERT-AU-2024-001", data.getCertificateNumber());
        assertEquals(2024, data.getPassingYear());
    }
}
