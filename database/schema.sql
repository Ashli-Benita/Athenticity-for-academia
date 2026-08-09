-- ====================================================================
-- AI-Powered Academic Authenticity Validator - Database Schema (MySQL 8)
-- DEMO / TRUSTED SAMPLE DATA INCLUDED
-- ====================================================================

CREATE DATABASE IF NOT EXISTS academic_authenticity;
USE academic_authenticity;

-- 1. Universities Table
CREATE TABLE IF NOT EXISTS universities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL UNIQUE,
    code VARCHAR(50) NOT NULL UNIQUE,
    state VARCHAR(100),
    country VARCHAR(100) DEFAULT 'India',
    status VARCHAR(30) DEFAULT 'ACTIVE',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. Admins Table
CREATE TABLE IF NOT EXISTS admins (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(30) DEFAULT 'ROLE_ADMIN',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 3. Students Table
CREATE TABLE IF NOT EXISTS students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    register_number VARCHAR(50) NOT NULL UNIQUE,
    department VARCHAR(100) NOT NULL,
    degree VARCHAR(100) NOT NULL,
    university VARCHAR(150) NOT NULL,
    passing_year INT NOT NULL,
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 4. Certificates Table
CREATE TABLE IF NOT EXISTS certificates (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    certificate_number VARCHAR(100) NOT NULL UNIQUE,
    student_id BIGINT NOT NULL,
    issue_date DATE,
    certificate_type VARCHAR(100) DEFAULT 'Degree Certificate',
    status VARCHAR(30) DEFAULT 'VALID',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_certificates_student FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE
);

-- 5. Verification History Table
CREATE TABLE IF NOT EXISTS verification_history (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    certificate_id BIGINT,
    status VARCHAR(50) NOT NULL, -- VERIFIED, NOT_VERIFIED, NEEDS_MANUAL_REVIEW
    confidence_score DOUBLE PRECISION NOT NULL,
    remarks TEXT,
    verified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    verifier_name VARCHAR(100) DEFAULT 'System Automated OCR',
    verifier_email VARCHAR(100) DEFAULT 'system@authenticity.val',
    ip_address VARCHAR(45) DEFAULT '127.0.0.1',
    CONSTRAINT fk_history_certificate FOREIGN KEY (certificate_id) REFERENCES certificates(id) ON DELETE SET NULL
);

-- ====================================================================
-- SEED DATA (DEMO / TRUSTED SAMPLE DATA FOR HACKATHON DEMONSTRATION)
-- NOTE: This database contains static trusted demo records for demonstration.
-- ====================================================================

-- Seed Universities
INSERT INTO universities (id, name, code, state, country) VALUES
(1, 'Anna University', 'ANNAU', 'Tamil Nadu', 'India'),
(2, 'Indian Institute of Technology Madras', 'IITM', 'Tamil Nadu', 'India'),
(3, 'University of Delhi', 'DU', 'Delhi', 'India'),
(4, 'University of Mumbai', 'MU', 'Maharashtra', 'India'),
(5, 'Bangalore University', 'BU', 'Karnataka', 'India'),
(6, 'Stanford University', 'STAN', 'California', 'USA'),
(7, 'Massachusetts Institute of Technology', 'MIT', 'Massachusetts', 'USA'),
(8, 'Jawaharlal Nehru University', 'JNU', 'Delhi', 'India'),
(9, 'Osmania University', 'OU', 'Telangana', 'India'),
(10, 'National University of Singapore', 'NUS', 'Singapore', 'Singapore')
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- Seed Students
INSERT INTO students (id, student_name, register_number, degree, department, university, passing_year, email, phone) VALUES
(1, 'John Doe', 'REG-2024-001', 'Bachelor of Engineering', 'Computer Science and Engineering', 'Anna University', 2024, 'john.doe@example.com', '+919876543210'),
(2, 'Alice Smith', 'REG-2024-002', 'Bachelor of Technology', 'Information Technology', 'Indian Institute of Technology Madras', 2023, 'alice.smith@example.com', '+919876543211'),
(3, 'Priya Sharma', 'REG-2024-003', 'Master of Computer Applications', 'Computer Science', 'University of Delhi', 2024, 'priya.sharma@example.com', '+919876543212'),
(4, 'Rahul Kumar', 'REG-2024-004', 'Bachelor of Technology', 'Electrical Engineering', 'University of Mumbai', 2022, 'rahul.kumar@example.com', '+919876543213'),
(5, 'David Miller', 'REG-2024-005', 'Bachelor of Science', 'Data Science', 'Bangalore University', 2023, 'david.miller@example.com', '+919876543214'),
(6, 'Emma Watson', 'REG-2024-006', 'Master of Science', 'Artificial Intelligence', 'Stanford University', 2024, 'emma.watson@example.com', '+14155552671'),
(7, 'Rajesh Patel', 'REG-2024-007', 'Bachelor of Engineering', 'Mechanical Engineering', 'Anna University', 2021, 'rajesh.patel@example.com', '+919876543216'),
(8, 'Sophia Chen', 'REG-2024-008', 'Master of Technology', 'Cyber Security', 'Massachusetts Institute of Technology', 2024, 'sophia.chen@example.com', '+16175550192'),
(9, 'Michael Brown', 'REG-2024-009', 'Bachelor of Technology', 'Civil Engineering', 'Jawaharlal Nehru University', 2023, 'michael.brown@example.com', '+919876543218'),
(10, 'Anita Roy', 'REG-2024-010', 'Bachelor of Science', 'Biotechnology', 'Osmania University', 2024, 'anita.roy@example.com', '+919876543219')
ON DUPLICATE KEY UPDATE student_name=VALUES(student_name);

-- Seed Certificates
INSERT INTO certificates (id, certificate_number, student_id, certificate_type, issue_date, status) VALUES
(1, 'CERT-2024-001', 1, 'Degree Certificate', '2024-06-15', 'VALID'),
(2, 'CERT-2024-002', 2, 'Degree Certificate', '2023-05-20', 'VALID'),
(3, 'CERT-2024-003', 3, 'Postgraduate Degree', '2024-07-10', 'VALID'),
(4, 'CERT-2024-004', 4, 'Degree Certificate', '2022-06-01', 'VALID'),
(5, 'CERT-2024-005', 5, 'Degree Certificate', '2023-08-14', 'VALID'),
(6, 'CERT-2024-006', 6, 'Master Degree', '2024-06-30', 'VALID'),
(7, 'CERT-2024-007', 7, 'Degree Certificate', '2021-05-18', 'VALID'),
(8, 'CERT-2024-008', 8, 'Master Degree', '2024-05-25', 'VALID'),
(9, 'CERT-2024-009', 9, 'Degree Certificate', '2023-07-12', 'VALID'),
(10, 'CERT-2024-010', 10, 'Degree Certificate', '2024-06-05', 'VALID')
ON DUPLICATE KEY UPDATE certificate_number=VALUES(certificate_number);

-- Initial Verification History Records (for history demo)
INSERT INTO verification_history (id, certificate_id, status, confidence_score, remarks, verified_at) VALUES
(1, 1, 'VERIFIED', 100.0, 'All required fields matched trusted record.', '2026-08-01 10:15:00'),
(2, 2, 'VERIFIED', 95.0, 'Student name, register number, and degree matched.', '2026-08-02 11:30:00'),
(3, 3, 'NEEDS MANUAL REVIEW', 65.0, 'Minor variation in university name extraction.', '2026-08-03 14:20:00'),
(4, NULL, 'NOT VERIFIED', 0.0, 'No matching record found in sample database.', '2026-08-04 09:45:00'),
(5, 5, 'VERIFIED', 100.0, 'Register number and student details verified.', '2026-08-05 16:00:00')
ON DUPLICATE KEY UPDATE status=VALUES(status);
