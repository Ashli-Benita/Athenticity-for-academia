# Requirements Document - AI-Powered Academic Authenticity Validator

## 1. Functional Requirements

### 1.1 Document Upload & Validation
- **Supported Formats**: PDF, PNG, JPG, JPEG.
- **Maximum File Size**: 10 MB.
- **Validation**: Client-side and server-side validation to reject unsupported file extensions or oversized files.

### 1.2 Text Extraction & OCR Subsystem
- **PDF Extraction**: Utilize Apache PDFBox to strip text from searchable PDF documents. Scanned PDF fallback via high-resolution image rendering.
- **Image OCR**: Utilize Tesseract OCR (Tess4J) to extract textual content from uploaded image files.
- **Extracted Fields**:
  - `studentName`
  - `registerNumber`
  - `degree`
  - `department`
  - `university`
  - `passingYear`
  - `certificateNumber`

### 1.3 Data Normalization & Database Verification
- Trim whitespace, convert characters for comparison, normalize spaces, and handle OCR inaccuracies safely.
- Compare extracted fields against MySQL sample tables (`students`, `certificates`, `universities`).
- Compute weighted match confidence score (0 - 100%).

### 1.4 Verification Verdict Categorization
- `VERIFIED`: Matching trusted record found and primary fields match (confidence &ge; 80%).
- `NOT_VERIFIED`: No matching record found in sample database (confidence = 0%).
- `NEEDS_MANUAL_REVIEW`: Fields extracted with partial confidence or minor mismatch (confidence 40% - 79%).

### 1.5 Audit Trail & History Log
- Log all verification requests into `verification_history` table with status, confidence score, remarks, and timestamp.
- Provide tabular history view on frontend with search and filtering capabilities.

---

## 2. Non-Functional Requirements

- **Performance**: Document upload and verification analysis response time within 2 seconds.
- **Reliability**: Safe fallback mechanisms for image text extraction when Tesseract native binaries are missing.
- **User Interface**: Modern, responsive Bootstrap 5 interface with distinct color-coded status badges (Green = VERIFIED, Red = NOT VERIFIED, Yellow = NEEDS MANUAL REVIEW).
- **Security**: Parameterized JPA database queries to prevent SQL injection; restricted file permissions.

---

## 3. Disclaimers & Limitations

- The system operates strictly using **seeded sample database records** for hackathon demonstration purposes.
- OCR extraction verifies content consistency against sample database records and does not constitute official university API authentication.
