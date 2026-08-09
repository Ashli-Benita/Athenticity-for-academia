# Hackathon Presentation Slide Deck (12 Slides)

## Slide 1: Title & Introduction
- **Project Title**: AI-Powered Academic Authenticity Validator
- **Tagline**: Automated Certificate Verification via OCR & Multi-Factor Matching
- **Team**: Engineering & AI Development Team

---

## Slide 2: Problem Statement
- Proliferation of counterfeit degree certificates & academic fraud.
- Manual background checks require days of back-and-forth email verification.
- Human error risks in manual certificate verification.

---

## Slide 3: Existing System Limitations
- Paper-based visual inspections are slow and easy to forge.
- Lack of standardized verification APIs across universities.
- High cost per background check for corporate recruiters.

---

## Slide 4: Proposed Solution
- End-to-end automated software solution.
- OCR text extraction from `.pdf`, `.png`, `.jpg` certificate files.
- Algorithmic weighted confidence calculation against authoritative MySQL database records.

---

## Slide 5: System Architecture Overview
- **Frontend**: React 19 SPA with Bootstrap UI and dynamic status indicators.
- **Backend**: Spring Boot 3.5.x Java microservice with REST controllers.
- **OCR Subsystem**: Apache PDFBox + Tess4J Tesseract OCR.
- **Security**: Spring Security 6 & JWT stateless sessions.

---

## Slide 6: Technology Stack
- Java 25, Spring Boot 3.5.x, Spring Data JPA
- React 19, Vite, Bootstrap 5, Axios
- MySQL 8.0, Docker, Docker Compose, Nginx

---

## Slide 7: OCR & Data Parsing Workflow
1. Document upload (.pdf / .png / .jpg).
2. Format-aware extraction using PDFBox or Tess4J.
3. Regular expression extraction for Register Number, Student Name, Degree, Department, Year.

---

## Slide 8: Verification Algorithm & Scoring
- **Student Name Match**: 25%
- **Register Number Exact Match**: 25%
- **Department Match**: 15%
- **Degree Title Match**: 15%
- **University Match**: 10%
- **Passing Year Match**: 10%
- **Status Assignment**: `VERIFIED` (&ge;85%), `NEEDS MANUAL REVIEW` (50-84%), `NOT VERIFIED` (&lt;50%).

---

## Slide 9: Relational Database Schema
- Normalized structure: `students`, `certificates`, `verification_history`, `admins`, `universities`.

---

## Slide 10: Enterprise Security Features
- Stateless JWT authentication headers.
- BCrypt salted password hashing.
- Role-based authorization for administrative operations.

---

## Slide 11: Live Demonstration Highlights
- Uploading sample valid certificate `REG-2024-001`.
- Live confidence score generation (100% VERIFIED).
- Audit trail entry stored in History page.

---

## Slide 12: Future Expansion Scope
- Decentralized verification via Polygon / Ethereum Smart Contracts.
- Mobile camera document scanning integration.
