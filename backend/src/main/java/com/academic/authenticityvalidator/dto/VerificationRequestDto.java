package com.academic.authenticityvalidator.dto;

public class VerificationRequestDto {
    private String studentName;
    private String registerNumber;
    private String degree;
    private String department;
    private String university;
    private Integer passingYear;
    private String certificateNumber;
    private String filePath;

    public VerificationRequestDto() {}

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

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }

    public static VerificationRequestDtoBuilder builder() { return new VerificationRequestDtoBuilder(); }

    public static class VerificationRequestDtoBuilder {
        private String studentName;
        private String registerNumber;
        private String degree;
        private String department;
        private String university;
        private Integer passingYear;
        private String certificateNumber;
        private String filePath;

        public VerificationRequestDtoBuilder studentName(String studentName) { this.studentName = studentName; return this; }
        public VerificationRequestDtoBuilder registerNumber(String registerNumber) { this.registerNumber = registerNumber; return this; }
        public VerificationRequestDtoBuilder degree(String degree) { this.degree = degree; return this; }
        public VerificationRequestDtoBuilder department(String department) { this.department = department; return this; }
        public VerificationRequestDtoBuilder university(String university) { this.university = university; return this; }
        public VerificationRequestDtoBuilder passingYear(Integer passingYear) { this.passingYear = passingYear; return this; }
        public VerificationRequestDtoBuilder certificateNumber(String certificateNumber) { this.certificateNumber = certificateNumber; return this; }
        public VerificationRequestDtoBuilder filePath(String filePath) { this.filePath = filePath; return this; }

        public VerificationRequestDto build() {
            VerificationRequestDto dto = new VerificationRequestDto();
            dto.setStudentName(this.studentName);
            dto.setRegisterNumber(this.registerNumber);
            dto.setDegree(this.degree);
            dto.setDepartment(this.department);
            dto.setUniversity(this.university);
            dto.setPassingYear(this.passingYear);
            dto.setCertificateNumber(this.certificateNumber);
            dto.setFilePath(this.filePath);
            return dto;
        }
    }
}
