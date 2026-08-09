-- Database Initialization Script for MySQL 8 Container
CREATE DATABASE IF NOT EXISTS authenticity_db;
USE authenticity_db;

-- 1. Universities Table
CREATE TABLE IF NOT EXISTS universities (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    university_name VARCHAR(150) NOT NULL UNIQUE,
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
    status VARCHAR(50) NOT NULL,
    confidence_score DOUBLE PRECISION NOT NULL,
    verified_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    remarks TEXT,
    verifier_name VARCHAR(100) DEFAULT 'System Automated OCR',
    verifier_email VARCHAR(100) DEFAULT 'system@authenticity.val',
    ip_address VARCHAR(45) DEFAULT '127.0.0.1',
    CONSTRAINT fk_history_certificate FOREIGN KEY (certificate_id) REFERENCES certificates(id) ON DELETE SET NULL
);

-- Seed Data
INSERT INTO universities (university_name, code, state, country, status) VALUES
('Anna University', 'AU-TN-01', 'Tamil Nadu', 'India', 'ACTIVE'),
('Indian Institute of Technology Madras', 'IITM-01', 'Tamil Nadu', 'India', 'ACTIVE'),
('Delhi University', 'DU-DL-01', 'Delhi', 'India', 'ACTIVE'),
('Mumbai University', 'MU-MH-01', 'Maharashtra', 'India', 'ACTIVE'),
('Bangalore University', 'BU-KA-01', 'Karnataka', 'India', 'ACTIVE')
ON DUPLICATE KEY UPDATE university_name=VALUES(university_name);

INSERT INTO admins (username, email, password, role) VALUES
('admin', 'admin@authenticity.val', '$2a$10$7qYxSg/8k1x.5y3v7g5u0.q1z2x3c4v5b6n7m8a9b0c1d2e3f4', 'ROLE_ADMIN'),
('superadmin', 'superadmin@authenticity.val', '$2a$10$7qYxSg/8k1x.5y3v7g5u0.q1z2x3c4v5b6n7m8a9b0c1d2e3f4', 'ROLE_SUPER_ADMIN')
ON DUPLICATE KEY UPDATE username=VALUES(username);

INSERT INTO students (student_name, register_number, department, degree, university, passing_year, email, phone) VALUES
('Aarav Sharma', 'REG-2024-001', 'Computer Science and Engineering', 'Bachelor of Engineering', 'Anna University', 2024, 'aarav.sharma@gmail.com', '+91-9876543210'),
('Ananya Roy', 'REG-2024-002', 'Information Technology', 'Bachelor of Technology', 'IIT Madras', 2024, 'ananya.roy@gmail.com', '+91-9876543211'),
('Rohan Verma', 'REG-2024-003', 'Electrical Engineering', 'Bachelor of Technology', 'Delhi University', 2024, 'rohan.verma@gmail.com', '+91-9876543212')
ON DUPLICATE KEY UPDATE student_name=VALUES(student_name);

INSERT INTO certificates (certificate_number, student_id, issue_date, certificate_type, status) VALUES
('CERT-AU-2024-001', 1, '2024-06-15', 'Degree Certificate', 'VALID'),
('CERT-IITM-2024-002', 2, '2024-06-20', 'Degree Certificate', 'VALID')
ON DUPLICATE KEY UPDATE certificate_number=VALUES(certificate_number);
