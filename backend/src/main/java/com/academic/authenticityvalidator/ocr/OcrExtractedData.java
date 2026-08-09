package com.academic.authenticityvalidator.ocr;

public class OcrExtractedData {
    private String studentName;
    private String registerNumber;
    private String degree;
    private String department;
    private String university;
    private Integer passingYear;
    private String certificateNumber;
    private String issueDate;
    private String rawText;

    public OcrExtractedData() {}

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getRegisterNumber() { return registerNumber; }
    public void setRegisterNumber(String registerNumber) { this.registerNumber = registerNumber; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }

    public Integer getPassingYear() { return passingYear; }
    public void setPassingYear(Integer passingYear) { this.passingYear = passingYear; }

    public String getCertificateNumber() { return certificateNumber; }
    public void setCertificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; }

    public String getIssueDate() { return issueDate; }
    public void setIssueDate(String issueDate) { this.issueDate = issueDate; }

    public String getRawText() { return rawText; }
    public void setRawText(String rawText) { this.rawText = rawText; }

    public static OcrExtractedDataBuilder builder() { return new OcrExtractedDataBuilder(); }

    public static class OcrExtractedDataBuilder {
        private String studentName;
        private String registerNumber;
        private String degree;
        private String department;
        private String university;
        private Integer passingYear;
        private String certificateNumber;
        private String issueDate;
        private String rawText;

        public OcrExtractedDataBuilder studentName(String studentName) { this.studentName = studentName; return this; }
        public OcrExtractedDataBuilder registerNumber(String registerNumber) { this.registerNumber = registerNumber; return this; }
        public OcrExtractedDataBuilder degree(String degree) { this.degree = degree; return this; }
        public OcrExtractedDataBuilder department(String department) { this.department = department; return this; }
        public OcrExtractedDataBuilder university(String university) { this.university = university; return this; }
        public OcrExtractedDataBuilder passingYear(Integer passingYear) { this.passingYear = passingYear; return this; }
        public OcrExtractedDataBuilder certificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; return this; }
        public OcrExtractedDataBuilder issueDate(String issueDate) { this.issueDate = issueDate; return this; }
        public OcrExtractedDataBuilder rawText(String rawText) { this.rawText = rawText; return this; }

        public OcrExtractedData build() {
            OcrExtractedData data = new OcrExtractedData();
            data.setStudentName(this.studentName);
            data.setRegisterNumber(this.registerNumber);
            data.setDegree(this.degree);
            data.setDepartment(this.department);
            data.setUniversity(this.university);
            data.setPassingYear(this.passingYear);
            data.setCertificateNumber(this.certificateNumber);
            data.setIssueDate(this.issueDate);
            data.setRawText(this.rawText);
            return data;
        }
    }
}
