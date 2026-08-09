-- ====================================================================
-- AI-Powered Academic Authenticity Validator - Seed Data (MySQL 8)
-- ====================================================================

USE authenticity_db;

-- 1. Universities Seed Data
INSERT INTO universities (university_name, code, state, country, status) VALUES
('Anna University', 'AU-TN-01', 'Tamil Nadu', 'India', 'ACTIVE'),
('Indian Institute of Technology Madras', 'IITM-01', 'Tamil Nadu', 'India', 'ACTIVE'),
('Delhi University', 'DU-DL-01', 'Delhi', 'India', 'ACTIVE'),
('Mumbai University', 'MU-MH-01', 'Maharashtra', 'India', 'ACTIVE'),
('Bangalore University', 'BU-KA-01', 'Karnataka', 'India', 'ACTIVE')
ON DUPLICATE KEY UPDATE university_name=VALUES(university_name);

-- 2. Admins Seed Data
INSERT INTO admins (username, email, password, role) VALUES
('admin', 'admin@authenticity.val', '$2a$10$7qYxSg/8k1x.5y3v7g5u0.q1z2x3c4v5b6n7m8a9b0c1d2e3f4', 'ROLE_ADMIN'),
('superadmin', 'superadmin@authenticity.val', '$2a$10$7qYxSg/8k1x.5y3v7g5u0.q1z2x3c4v5b6n7m8a9b0c1d2e3f4', 'ROLE_SUPER_ADMIN')
ON DUPLICATE KEY UPDATE username=VALUES(username);

-- 3. Students Seed Data (20 records)
INSERT INTO students (student_name, register_number, department, degree, university, passing_year, email, phone) VALUES
('Aarav Sharma', 'REG-2024-001', 'Computer Science and Engineering', 'Bachelor of Engineering', 'Anna University', 2024, 'aarav.sharma@gmail.com', '+91-9876543210'),
('Ananya Roy', 'REG-2024-002', 'Information Technology', 'Bachelor of Technology', 'IIT Madras', 2024, 'ananya.roy@gmail.com', '+91-9876543211'),
('Rohan Verma', 'REG-2024-003', 'Electrical Engineering', 'Bachelor of Technology', 'Delhi University', 2024, 'rohan.verma@gmail.com', '+91-9876543212'),
('Priya Patel', 'REG-2024-004', 'Mechanical Engineering', 'Bachelor of Engineering', 'Mumbai University', 2024, 'priya.patel@gmail.com', '+91-9876543213'),
('Vikram Singh', 'REG-2024-005', 'Civil Engineering', 'Bachelor of Engineering', 'Bangalore University', 2024, 'vikram.singh@gmail.com', '+91-9876543214'),
('Sneha Iyer', 'REG-2024-006', 'Computer Science and Engineering', 'Bachelor of Engineering', 'Anna University', 2024, 'sneha.iyer@gmail.com', '+91-9876543215'),
('Aditya Joshi', 'REG-2024-007', 'Data Science', 'Bachelor of Science', 'IIT Madras', 2024, 'aditya.joshi@gmail.com', '+91-9876543216'),
('Kavya Nair', 'REG-2024-008', 'Biotechnology', 'Bachelor of Technology', 'Bangalore University', 2024, 'kavya.nair@gmail.com', '+91-9876543217'),
('Rahul Gupta', 'REG-2024-009', 'Computer Science and Engineering', 'Master of Technology', 'Delhi University', 2024, 'rahul.gupta@gmail.com', '+91-9876543218'),
('Meera Kapoor', 'REG-2024-010', 'Artificial Intelligence', 'Bachelor of Technology', 'Anna University', 2024, 'meera.kapoor@gmail.com', '+91-9876543219'),
('Arjun Reddy', 'REG-2025-011', 'Cyber Security', 'Bachelor of Technology', 'IIT Madras', 2025, 'arjun.reddy@gmail.com', '+91-9876543220'),
('Diya Sen', 'REG-2025-012', 'Information Technology', 'Bachelor of Engineering', 'Mumbai University', 2025, 'diya.sen@gmail.com', '+91-9876543221'),
('Siddharth Malhotra', 'REG-2025-013', 'Electronics & Comm.', 'Bachelor of Engineering', 'Delhi University', 2025, 'siddharth.m@gmail.com', '+91-9876543222'),
('Riya Das', 'REG-2025-014', 'Computer Science and Engineering', 'Master of Science', 'Bangalore University', 2025, 'riya.das@gmail.com', '+91-9876543223'),
('Karan Mehta', 'REG-2025-015', 'Mechanical Engineering', 'Bachelor of Technology', 'Anna University', 2025, 'karan.mehta@gmail.com', '+91-9876543224'),
('Pooja Agarwal', 'REG-2025-016', 'Data Analytics', 'Bachelor of Science', 'IIT Madras', 2025, 'pooja.agarwal@gmail.com', '+91-9876543225'),
('Harsh Vardhan', 'REG-2025-017', 'Software Engineering', 'Bachelor of Technology', 'Delhi University', 2025, 'harsh.vardhan@gmail.com', '+91-9876543226'),
('Ishita Bhatia', 'REG-2025-018', 'Artificial Intelligence', 'Master of Technology', 'Mumbai University', 2025, 'ishita.bhatia@gmail.com', '+91-9876543227'),
('Devendra Kumar', 'REG-2025-019', 'Electrical Engineering', 'Bachelor of Engineering', 'Anna University', 2025, 'devendra.kumar@gmail.com', '+91-9876543228'),
('Tanvi Deshmukh', 'REG-2025-020', 'Computer Science and Engineering', 'Bachelor of Engineering', 'Bangalore University', 2025, 'tanvi.deshmukh@gmail.com', '+91-9876543229')
ON DUPLICATE KEY UPDATE student_name=VALUES(student_name);

-- 4. Certificates Seed Data
INSERT INTO certificates (certificate_number, student_id, issue_date, certificate_type, status) VALUES
('CERT-AU-2024-001', 1, '2024-06-15', 'Degree Certificate', 'VALID'),
('CERT-IITM-2024-002', 2, '2024-06-20', 'Degree Certificate', 'VALID'),
('CERT-DU-2024-003', 3, '2024-06-25', 'Degree Certificate', 'VALID'),
('CERT-MU-2024-004', 4, '2024-07-01', 'Degree Certificate', 'VALID'),
('CERT-BU-2024-005', 5, '2024-07-05', 'Degree Certificate', 'VALID')
ON DUPLICATE KEY UPDATE certificate_number=VALUES(certificate_number);

-- 5. Verification History Seed Data
INSERT INTO verification_history (certificate_id, status, confidence_score, verified_at, remarks, verifier_name) VALUES
(1, 'VERIFIED', 98.5, CURRENT_TIMESTAMP, 'All extracted certificate parameters matched official university records perfectly.', 'System Automated OCR'),
(2, 'VERIFIED', 96.2, CURRENT_TIMESTAMP, 'Register number, degree, and student name matched database record.', 'System Automated OCR'),
(3, 'NEEDS MANUAL REVIEW', 74.0, CURRENT_TIMESTAMP, 'Minor discrepancy in department spelling extracted by OCR.', 'System Automated OCR')
ON DUPLICATE KEY UPDATE confidence_score=VALUES(confidence_score);
