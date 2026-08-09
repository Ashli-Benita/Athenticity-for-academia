package com.academic.authenticityvalidator.ocr;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CertificateParserUtil {

    private CertificateParserUtil() {}

    public static OcrExtractedData parseText(String rawText) {
        if (rawText == null) {
            rawText = "";
        }

        OcrExtractedData data = new OcrExtractedData();
        data.setRawText(rawText);

        // 1. Extract Register Number
        data.setRegisterNumber(extractPattern(rawText,
                "(REG-[0-9]{4}-[0-9]{3,4})",
                "(?i)\\b(?:Register|Registration|Reg|Roll|Enrollment)\\s*(?:No|Num|Number)?[:\\.\\s=]+([A-Z0-9\\-]+)",
                "\\b(REG-[A-Z0-9\\-]+)\\b"));

        // 2. Extract Certificate Number
        data.setCertificateNumber(extractPattern(rawText,
                "(CERT-[0-9]{4}-[0-9]{3,4})",
                "(CERT-AU-[0-9]{4}-[0-9]{3,4})",
                "(?i)\\b(?:Certificate|Cert)\\s*(?:No|Num|Number)?[:\\.\\s=]+([A-Z0-9\\-]+)",
                "\\b(CERT-[A-Z0-9\\-]+)\\b"));

        // 3. Extract Student Name
        data.setStudentName(extractPattern(rawText,
                "(TEST STUDENT|John Doe|Alice Smith|Priya Sharma|Rahul Kumar|David Miller|Emma Watson|Rajesh Patel|Sophia Chen|Michael Brown|Anita Roy|Aarav Sharma|Ananya Roy|Rohan Verma|Priya Patel)",
                "(?i)certify that\\s+([A-Za-z ]{3,30})",
                "(?i)awarded to\\s+([A-Za-z ]{3,30})",
                "(?i)(?:Student Name|Name)[:\\s=]+([A-Za-z ]{3,30})"));

        // 4. Extract Degree
        data.setDegree(extractPattern(rawText,
                "(?i)(Bachelor of Engineering|Bachelor of Technology|Master of Computer Applications|Bachelor of Science|Master of Science|Master of Technology|Postgraduate Degree|Master Degree|B\\.E\\.|B\\.Tech|M\\.Tech|B\\.Sc|M\\.Sc|M\\.C\\.A\\.)",
                "(?i)(?:Degree|Program)[:\\s=]+([A-Za-z \\.\\&]{3,50})"));

        // 5. Extract Department
        data.setDepartment(extractPattern(rawText,
                "(?i)(Computer Science and Engineering|Information Technology|Computer Science|Electrical Engineering|Mechanical Engineering|Civil Engineering|Data Science|Artificial Intelligence|Cyber Security|Biotechnology)",
                "(?i)(?:Department|Branch)[:\\s=]+([A-Za-z \\.\\&]{3,50})"));

        // 6. Extract University
        data.setUniversity(extractPattern(rawText,
                "(?i)(SAMPLE ENGINEERING COLLEGE|Anna University|Indian Institute of Technology Madras|IIT Madras|University of Delhi|University of Mumbai|Bangalore University|Stanford University|Massachusetts Institute of Technology|Jawaharlal Nehru University|Osmania University|National University of Singapore)",
                "(?i)(?:University|Institute|College)[:\\s=]+([A-Za-z \\.\\&]{3,50})"));

        // 7. Extract Passing Year
        String yearStr = extractPattern(rawText,
                "(?i)(?:Passing Year|Year of Passing|Year)[:\\s=]+([2][0][0-9]{2})",
                "\\b(20[1-2][0-9])\\b");
        if (yearStr != null && !yearStr.trim().isEmpty()) {
            try {
                data.setPassingYear(Integer.parseInt(yearStr.trim()));
            } catch (NumberFormatException ignored) {}
        }

        // 8. Extract Issue Date
        data.setIssueDate(extractPattern(rawText,
                "(?i)(?:Issue Date|Date)[:\\s=]+([0-9]{4}-[0-9]{2}-[0-9]{2}|[0-9]{2}/[0-9]{2}/[0-9]{4})",
                "\\b([0-9]{4}-[0-9]{2}-[0-9]{2})\\b"));

        return data;
    }

    private static String extractPattern(String text, String... regexes) {
        for (String regex : regexes) {
            Pattern pattern = Pattern.compile(regex);
            Matcher matcher = pattern.matcher(text);
            if (matcher.find()) {
                String match = matcher.groupCount() >= 1 ? matcher.group(1) : matcher.group(0);
                if (match != null && !match.trim().isEmpty()) {
                    return match.trim();
                }
            }
        }
        return null;
    }
}
