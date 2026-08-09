# Database Documentation - MySQL 8

Database Name: `academic_validator` / `authenticity_db`

## Table Schemas

### 1. `universities`
Stores recognized university entities and state codes.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier |
| `university_name` | VARCHAR(150) | NOT NULL, UNIQUE | Official university name |
| `code` | VARCHAR(50) | NOT NULL, UNIQUE | University state registration code |
| `state` | VARCHAR(100) | NULLABLE | State location |
| `country` | VARCHAR(100) | DEFAULT 'India' | Country |
| `status` | VARCHAR(30) | DEFAULT 'ACTIVE' | Institution status |

---

### 2. `students`
Stores official student academic records.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier |
| `student_name` | VARCHAR(100) | NOT NULL | Full student name |
| `register_number` | VARCHAR(50) | NOT NULL, UNIQUE | University registration number |
| `department` | VARCHAR(100) | NOT NULL | Academic branch |
| `degree` | VARCHAR(100) | NOT NULL | Degree title (e.g., B.E., B.Tech) |
| `university` | VARCHAR(150) | NOT NULL | Awarding university |
| `passing_year` | INT | NOT NULL | Year of graduation |
| `email` | VARCHAR(100) | UNIQUE | Student email |
| `phone` | VARCHAR(20) | NULLABLE | Contact number |

---

### 3. `certificates`
Stores valid certificate serial numbers linked to students.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier |
| `certificate_number` | VARCHAR(100) | NOT NULL, UNIQUE | Unique certificate reference code |
| `student_id` | BIGINT | FOREIGN KEY -> students(id) | Linked student ID |
| `issue_date` | DATE | NULLABLE | Date of issue |
| `certificate_type` | VARCHAR(100) | DEFAULT 'Degree Certificate' | Document type |
| `status` | VARCHAR(30) | DEFAULT 'VALID' | Validity status |

---

### 4. `verification_history`
Stores audit history of verification evaluations.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier |
| `certificate_id` | BIGINT | FOREIGN KEY -> certificates(id) | Associated certificate ID |
| `status` | VARCHAR(50) | NOT NULL | VERIFIED, NOT VERIFIED, NEEDS MANUAL REVIEW |
| `confidence_score` | DOUBLE PRECISION | NOT NULL | Percentage score (0 - 100%) |
| `verified_at` | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Verification timestamp |
| `remarks` | TEXT | NULLABLE | Evaluation breakdown summary |

---

### 5. `admins`
Stores system admin accounts for authentication.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| `id` | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Unique identifier |
| `username` | VARCHAR(50) | NOT NULL, UNIQUE | Admin login username |
| `password` | VARCHAR(255) | NOT NULL | BCrypt encrypted password hash |
| `email` | VARCHAR(100) | NOT NULL, UNIQUE | Admin email address |
| `role` | VARCHAR(30) | DEFAULT 'ROLE_ADMIN' | System permission role |
