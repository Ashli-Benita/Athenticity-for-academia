# System Architecture Diagram

```mermaid
graph TD
    User[User / Verifier Browser] -->|HTTP / HTTPS Port 80| Frontend[React 19 + Vite Frontend App]
    Frontend -->|REST API Requests + Bearer JWT| Security[Spring Security 6 & JWT Auth Filter]
    Security -->|Authorized Request| Controllers[Spring Boot Rest Controllers]

    subgraph Backend Microservice Pipeline
        Controllers --> UploadCtrl[CertificateUploadController]
        Controllers --> VerifyCtrl[VerificationController]
        Controllers --> AuthCtrl[AuthController]

        VerifyCtrl --> OcrService[OCRService Engine]
        OcrService --> PDFBox[Apache PDFBox Parser]
        OcrService --> Tess4J[Tess4J Tesseract OCR]
        OcrService --> Parser[CertificateParser Engine]

        Parser --> Verifier[VerificationService Engine]
        Verifier --> ScoreCalculator[Weighted Confidence Calculator]
    end

    Verifier -->|Query Student & Certificate Records| Repositories[Spring Data JPA Repositories]
    Repositories -->|JDBC Connection Port 3306| Database[(MySQL 8.0 / H2 Database)]
```
