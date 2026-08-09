# Database Design & Schema Documentation

## Database Overview
The **AI-Powered Academic Authenticity Validator** uses a relational relational database model (MySQL 8.0 / H2) structured into 5 core entities: `students`, `certificates`, `verification_history`, `admins`, and `universities`.

---

## Entity Schema & Tables

### 1. `universities` Table
Stores accredited university records.

| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier |
| `university_name` | VARCHAR(150) | NOT NULL, UNIQUE | University full title |
| `code` | VARCHAR(50) | NOT NULL, UNIQUE | Institutional code |
| `state` | VARCHAR(100) | NULLABLE | State/Region |
| `country` | VARCHAR(100) | DEFAULT 'India' | Country |
| `status` | VARCHAR(30) | DEFAULT 'ACTIVE' | Accreditation status |
| `created_at` | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Record creation timestamp |

---

### 2. `admins` Table
Stores system administrators and verifier credentials.

| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique admin ID |
| `username` | VARCHAR(50) | NOT NULL, UNIQUE | Sign-in username |
| `email` | VARCHAR(100) | NOT NULL, UNIQUE | Email address |
| `password` | VARCHAR(255) | NOT NULL | BCrypt encrypted hash |
| `role` | VARCHAR(30) | DEFAULT 'ROLE_ADMIN' | System role |
| `created_at` | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Registration timestamp |

---

### 3. `students` Table
Stores verified student academic records.

| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Primary key |
| `student_name` | VARCHAR(100) | NOT NULL | Full student name |
| `register_number` | VARCHAR(50) | NOT NULL, UNIQUE | University registration number |
| `department` | VARCHAR(100) | NOT NULL | Major / Branch |
| `degree` | VARCHAR(100) | NOT NULL | Degree title (e.g. B.E., B.Tech) |
| `university` | VARCHAR(150) | NOT NULL | Issuing university name |
| `passing_year` | INT | NOT NULL | Year of graduation |
| `email` | VARCHAR(100) | UNIQUE | Student email |
| `phone` | VARCHAR(20) | NULLABLE | Student contact phone |

---

### 4. `certificates` Table
Stores certificate issuance metadata linked to students.

| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Primary key |
| `certificate_number`| VARCHAR(100) | NOT NULL, UNIQUE | Official certificate serial number |
| `student_id` | BIGINT | FOREIGN KEY (`students.id`) | Foreign key linking student |
| `issue_date` | DATE | NULLABLE | Date of issue |
| `certificate_type` | VARCHAR(100) | DEFAULT 'Degree Certificate' | Document type |
| `status` | VARCHAR(30) | DEFAULT 'VALID' | Status flag (`VALID`, `REVOKED`) |

---

### 5. `verification_history` Table
Stores audit logs for all verification transactions executed.

| Column Name | Data Type | Constraints | Description |
| :--- | :--- | :--- | :--- |
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Audit log primary key |
| `certificate_id` | BIGINT | FOREIGN KEY (`certificates.id`) | Certificate link (NULL if not found) |
| `status` | VARCHAR(50) | NOT NULL | Status (`VERIFIED`, `NOT VERIFIED`, `MANUAL REVIEW`) |
| `confidence_score` | DOUBLE | NOT NULL | Score from 0.0 to 100.0 |
| `verified_at` | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Timestamp of evaluation |
| `remarks` | TEXT | NULLABLE | Detailed calculation log |
| `verifier_name` | VARCHAR(100) | DEFAULT 'System Automated OCR'| Verifier tag |
| `verifier_email` | VARCHAR(100) | DEFAULT 'system@authenticity.val' | Verifier email |
| `ip_address` | VARCHAR(45) | DEFAULT '127.0.0.1' | Request IP address |
