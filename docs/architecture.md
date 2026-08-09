# Architecture Document - AI-Powered Academic Authenticity Validator

## Overview

The **AI-Powered Academic Authenticity Validator** is designed as a multi-tier microservices-ready architecture for verifying academic certificates, diplomas, and official transcripts.

```
┌─────────────────┐       HTTP / REST       ┌─────────────────────────────┐
│                 │  ────────────────────>  │  Spring Boot REST API       │
│  React Frontend │                         │  (Java 25 / Spring Boot 3.5)│
│  (Vite + BS5)   │  <────────────────────  │                             │
└─────────────────┘        JSON Data        └──────────────┬──────────────┘
                                                           │
                                                           ▼
                                            ┌─────────────────────────────┐
                                            │  Document Processing        │
                                            │  & OCR Engine               │
                                            │  - Apache PDFBox            │
                                            │  - Tesseract OCR (Tess4J)   │
                                            └──────────────┬──────────────┘
                                                           │
                                                           ▼
                                            ┌─────────────────────────────┐
                                            │  Data Normalization         │
                                            │  & Parser Layer             │
                                            └──────────────┬──────────────┘
                                                           │
                                                           ▼
                                            ┌─────────────────────────────┐
                                            │  MySQL 8 Repository         │
                                            │  (Trusted Sample Records)   │
                                            └──────────────┬──────────────┘
                                                           │
                                                           ▼
                                            ┌─────────────────────────────┐
                                            │  Weighted Confidence        │
                                            │  Scoring & Verification Result│
                                            └─────────────────────────────┘
```

## System Workflow & Components

1. **User Client (React + Vite + Bootstrap 5)**:
   - Provides drag-and-drop interface for document uploads (PDF, PNG, JPG, JPEG <= 10MB).
   - Enforces format and size constraint validation on client side.
   - Communicates asynchronously via Axios REST calls.

2. **Backend Controller Layer (`controller`)**:
   - Accepts multipart upload requests at `POST /api/verify`.
   - Exposes health status at `GET /api/health`.
   - Provides verification history listing at `GET /api/verification/history` and single record retrieval at `GET /api/verification/{id}`.

3. **File Storage & Validation Service (`service`)**:
   - Saves uploaded certificates safely into designated storage.
   - Validates file content type and size limits.

4. **OCR & Text Extraction Subsystem (`ocr`)**:
   - Uses **Apache PDFBox** for direct text extraction from digital PDF documents.
   - Falls back to rendering PDF pages as high-DPI images if no selectable text layer is found.
   - Leverages **Tesseract OCR (Tess4J)** for processing image certificates.
   - Applies regex parsing (`CertificateParserUtil`) to extract:
     - `studentName`
     - `registerNumber`
     - `degree`
     - `department`
     - `university`
     - `passingYear`
     - `certificateNumber`

5. **Data Normalization & Weighted Evaluation (`service`)**:
   - Trims whitespace, ignores case, and normalizes repeated spaces.
   - Cross-references extracted fields against trusted MySQL database records (`students`, `certificates`, `universities`).
   - Calculates weighted confidence match score out of 100%:
     - Student Name: 25%
     - Register Number: 25%
     - Department: 15%
     - Degree: 15%
     - University: 10%
     - Passing Year: 10%

6. **Verdict & Persistence Layer (`entity`, `repository`)**:
   - Returns one of three final status verdicts:
     - `VERIFIED`: Match confidence &ge; 80%
     - `NEEDS_MANUAL_REVIEW`: Match confidence between 40% and 79%
     - `NOT_VERIFIED`: No matching record found or confidence &lt; 40%
   - Logs timestamped verification audit history into MySQL table `verification_history`.
