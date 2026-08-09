-- Seed Universities
INSERT INTO universities (id, university_name, code, state, country, created_at) VALUES
(1, 'Anna University', 'ANNAU', 'Tamil Nadu', 'India', NOW()),
(2, 'Indian Institute of Technology Madras', 'IITM', 'Tamil Nadu', 'India', NOW()),
(3, 'University of Delhi', 'DU', 'Delhi', 'India', NOW()),
(4, 'University of Mumbai', 'MU', 'Maharashtra', 'India', NOW()),
(5, 'Bangalore University', 'BU', 'Karnataka', 'India', NOW()),
(99, 'SAMPLE ENGINEERING COLLEGE', 'SEC', 'Tamil Nadu', 'India', NOW())
ON DUPLICATE KEY UPDATE university_name=VALUES(university_name);

-- Seed Students
INSERT INTO students (id, student_name, register_number, degree, department, university, passing_year, email, phone, created_at) VALUES
(1, 'John Doe', 'REG-2024-001', 'Bachelor of Engineering', 'Computer Science and Engineering', 'Anna University', 2024, 'john.doe@example.com', '+919876543210', NOW()),
(2, 'Alice Smith', 'REG-2024-002', 'Bachelor of Technology', 'Information Technology', 'Indian Institute of Technology Madras', 2023, 'alice.smith@example.com', '+919876543211', NOW()),
(3, 'Priya Sharma', 'REG-2024-003', 'Master of Computer Applications', 'Computer Science', 'University of Delhi', 2024, 'priya.sharma@example.com', '+919876543212', NOW()),
(4, 'Rahul Kumar', 'REG-2024-004', 'Bachelor of Technology', 'Electrical Engineering', 'University of Mumbai', 2022, 'rahul.kumar@example.com', '+919876543213', NOW()),
(5, 'David Miller', 'REG-2024-005', 'Bachelor of Science', 'Data Science', 'Bangalore University', 2023, 'david.miller@example.com', '+919876543214', NOW()),
(99, 'TEST STUDENT', 'REG-2025-999', 'Bachelor of Technology', 'Information Technology', 'SAMPLE ENGINEERING COLLEGE', 2025, 'test.student@example.com', '+919999999999', NOW())
ON DUPLICATE KEY UPDATE student_name=VALUES(student_name);

-- Seed Certificates
INSERT INTO certificates (id, certificate_number, student_id, certificate_type, issue_date, status, created_at) VALUES
(1, 'CERT-2024-001', 1, 'Degree Certificate', '2024-06-15', 'VALID', NOW()),
(2, 'CERT-2024-002', 2, 'Degree Certificate', '2023-05-20', 'VALID', NOW()),
(3, 'CERT-2024-003', 3, 'Postgraduate Degree', '2024-07-10', 'VALID', NOW()),
(4, 'CERT-2024-004', 4, 'Degree Certificate', '2022-06-01', 'VALID', NOW()),
(5, 'CERT-2024-005', 5, 'Degree Certificate', '2023-08-14', 'VALID', NOW()),
(99, 'CERT-2025-999', 99, 'Degree Certificate', '2025-05-15', 'VALID', NOW())
ON DUPLICATE KEY UPDATE certificate_number=VALUES(certificate_number);

-- Seed Verification History
INSERT INTO verification_history (id, certificate_id, status, confidence_score, remarks, verified_at) VALUES
(1, 1, 'VERIFIED', 100.0, 'All required fields matched trusted record.', '2026-08-01 10:15:00'),
(2, 2, 'VERIFIED', 95.0, 'Student name, register number, and degree matched.', '2026-08-02 11:30:00'),
(3, 3, 'NEEDS MANUAL REVIEW', 65.0, 'Minor variation in university name extraction.', '2026-08-03 14:20:00'),
(4, NULL, 'NOT VERIFIED', 0.0, 'No matching record found in sample database.', '2026-08-04 09:45:00'),
(5, 5, 'VERIFIED', 100.0, 'Register number and student details verified.', '2026-08-05 16:00:00')
ON DUPLICATE KEY UPDATE status=VALUES(status);
