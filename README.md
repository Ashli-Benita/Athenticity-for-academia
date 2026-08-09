# AI-Powered Academic Authenticity Validator

[![Build Status](https://img.shields.io/badge/Backend-Spring%20Boot%203.5.x-brightgreen)](https://spring.io/projects/spring-boot)
[![Frontend](https://img.shields.io/badge/Frontend-React%20%2B%20Vite%20%2B%20Bootstrap%205-blue)](https://react.dev)
[![Database](https://img.shields.io/badge/Database-MySQL%208-orange)](https://www.mysql.com)

An automated, full-stack artificial intelligence application designed to validate academic certificates, diplomas, and official transcripts using OCR text extraction, data normalization, and weighted database match evaluation against trusted sample records.

---

## 📌 Problem Statement

Academic credential fraud and diploma forgery pose major security and reputation risks to university admissions, employment screeners, and accreditation bodies. Manual verification of physical degree certificates is slow, error-prone, and expensive.

---

## 💡 Solution

The **AI-Powered Academic Authenticity Validator** automates credential verification:
1. **Document Upload**: Accepts PDF, PNG, JPG, or JPEG certificates up to 10MB.
2. **Automated Extraction (OCR)**: Extracts key certificate parameters (`studentName`, `registerNumber`, `degree`, `department`, `university`, `passingYear`, `certificateNumber`) using Apache PDFBox and Tesseract OCR.
3. **Data Normalization & Database Match**: Trims whitespace, normalizes character casing/spacing, and compares values against trusted MySQL database records using weighted scoring logic.
4. **Instant Verification Verdict**: Categorizes results into `VERIFIED` (Green), `NOT_VERIFIED` (Red), or `NEEDS_MANUAL_REVIEW` (Yellow).

---

## ✨ Features

- **Multi-Format Support**: Upload PDF documents or scanned certificate images.
- **Drag & Drop Upload Zone**: Client-side format and file size validation (max 10MB).
- **OCR Engine Integration**: Apache PDFBox for searchable PDFs + Tesseract OCR for image parsing.
- **Weighted Match Scoring Algorithm**: Evaluates student parameters across 6 weighted fields to calculate a 0-100% confidence score.
- **Color-Coded Status Badges**:
  - 🟢 **VERIFIED**: Trusted record found and primary fields match (&ge; 80% confidence).
  - 🔴 **NOT_VERIFIED**: No matching record found in sample database.
  - 🟡 **NEEDS_MANUAL_REVIEW**: Partial field match or low OCR extraction confidence (40-79%).
- **Verification History Audit Trail**: Searchable, filterable audit log of past verification requests.
- **Responsive UI**: Built with Bootstrap 5 and modern glassmorphism aesthetic.

---

## 🏗️ Architecture

```
React Frontend (Vite + Bootstrap 5)
        ↓  HTTP REST Calls / FormData
Spring Boot REST API (Java 21/25 + Spring Web)
        ↓
File Processing Subsystem
        ↓
OCR & Text Extraction (Apache PDFBox + Tesseract OCR)
        ↓
Field Extraction & Normalization
        ↓
MySQL 8 Database Comparison (Trusted Sample Records)
        ↓
Weighted Confidence Calculation & Verification Verdict
```

For full architectural details, see [docs/architecture.md](file:///c:/Users/KING/OneDrive/Desktop/autheniticity%20for%20academic%20validator/docs/architecture.md).

---

## 🛠️ Tech Stack

### Backend:
- **Java**: Java 21 / 25
- **Framework**: Spring Boot 3.5.x
- **Build Tool**: Maven
- **Database**: MySQL 8 (H2 in-memory for pure unit testing)
- **Data Access**: Spring Data JPA / Hibernate ORM
- **Validation**: Spring Validation API
- **OCR & PDF**: Apache PDFBox 3.0, Tess4J (Tesseract OCR wrapper)

### Frontend:
- **Framework**: React 18 / 19
- **Build Tool**: Vite 6
- **HTTP Client**: Axios
- **Routing**: React Router DOM v7
- **UI Framework**: Bootstrap 5 + Lucide React Icons

---

## 📋 Prerequisites

- **Java JDK 21+** (or Java 25)
- **Apache Maven 3.8+**
- **Node.js 18+** & **npm**
- **MySQL Server 8.0+**
- *(Optional)* **Tesseract OCR Engine** installed on host OS (System provides safe OCR fallback if Tesseract is not pre-installed)

---

## 🚀 Installation & Setup

### 1. Database Setup (MySQL 8)

1. Open your MySQL client (MySQL Workbench, phpMyAdmin, or CLI).
2. Execute the database schema and sample data script located at `database/schema.sql`:
   ```bash
   mysql -u root -p < database/schema.sql
   ```
3. This creates the database `academic_authenticity` and populates seed data for 10 trusted sample students, certificates, and universities.

### 2. Tesseract Setup (Optional)
- **Windows**: Download Tesseract OCR installer from [UB-Mannheim](https://github.com/UB-Mannheim/tesseract/wiki) and set `TESSDATA_PREFIX` environment variable to your tessdata directory.
- **Linux / macOS**: Install via package manager:
  ```bash
  sudo apt-get install tesseract-ocr
  ```

### 3. Backend Setup

1. Navigate to the backend directory:
   ```bash
   cd backend
   ```
2. Configure database credentials in `src/main/resources/application.properties` or set environment variables:
   - `DB_URL` (Default: `jdbc:mysql://localhost:3306/academic_authenticity`)
   - `DB_USERNAME` (Default: `root`)
   - `DB_PASSWORD` (Default: `root`)
3. Run backend unit & integration tests:
   ```bash
   mvn clean test
   ```
4. Start Spring Boot server:
   ```bash
   mvn spring-boot:run
   ```
   The backend API runs at `http://localhost:8080`.

### 4. Frontend Setup

1. Open a new terminal and navigate to the frontend directory:
   ```bash
   cd frontend
   ```
2. Install Node.js dependencies:
   ```bash
   npm install
   ```
3. Build production bundle to verify compilation:
   ```bash
   npm run build
   ```
4. Start Vite development server:
   ```bash
   npm run dev
   ```
   Open `http://localhost:5173` in your browser.

---

## 🔌 API Endpoints

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| **GET** | `/api/health` | Health check endpoint |
| **POST** | `/api/verify` | Upload certificate file (multipart/form-data) |
| **GET** | `/api/verification/{id}` | Get specific verification history record |
| **GET** | `/api/verification/history` | Get all verification audit logs |

For comprehensive payload schemas, see [docs/api-design.md](file:///c:/Users/KING/OneDrive/Desktop/autheniticity%20for%20academic%20validator/docs/api-design.md).

---

## 🧪 Seed Demo Records

Test verification against these pre-seeded trusted records in `database/schema.sql`:

| Register Number | Certificate Number | Student Name | University | Degree |
| :--- | :--- | :--- | :--- | :--- |
| `REG-2024-001` | `CERT-2024-001` | John Doe | Anna University | Bachelor of Engineering |
| `REG-2024-002` | `CERT-2024-002` | Alice Smith | IIT Madras | Bachelor of Technology |
| `REG-2024-003` | `CERT-2024-003` | Priya Sharma | University of Delhi | Master of Computer Applications |
| `REG-2024-004` | `CERT-2024-004` | Rahul Kumar | University of Mumbai | Bachelor of Technology |
| `REG-2024-005` | `CERT-2024-005` | David Miller | Bangalore University | Bachelor of Science |

---

## 🕹️ Demo Workflow

1. Navigate to `http://localhost:5173/upload`.
2. Select or drag-and-drop a degree certificate document (`.pdf`, `.png`, `.jpg`, `.jpeg` up to 10MB).
3. Click **Run Authenticity Verification**.
4. View the color-coded verification status card on `/result` with confidence score breakdown.
5. Click **View History** (`/history`) to inspect the audit log table.

---

## ⚠️ Limitations

- **Trusted Sample Database**: This hackathon MVP queries pre-seeded sample database records. It does not directly interface with live university databases.
- **OCR Notice**: OCR text extraction validates internal document consistency and database alignment. OCR alone does not prove physical paper authenticity without cryptographic signatures or QR verification.

---

## 🔮 Future Scope

- Direct Integration with Official University APIs & Registries
- DigiLocker & National Academic Depository (NAD) OAuth Integration
- Cryptographic QR Code Verification & Digital Signatures
- Advanced Document Forgery & Image Tampering AI Models
- Blockchain-based Immutable Credential Ledger
