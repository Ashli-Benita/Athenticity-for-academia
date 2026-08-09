# Certificate Verification Sequence Diagram

```mermaid
sequenceDiagram
    autonumber
    actor User as User / Verifier
    participant UI as React 19 Frontend
    participant API as VerificationController
    participant OCR as OCRService Engine
    participant Parser as CertificateParser
    participant Service as VerificationService
    participant DB as MySQL Database

    User->>UI: Selects & Uploads Certificate (.pdf / .png / .jpg)
    UI->>API: POST /api/verify (Multipart Form File)
    API->>OCR: extractText(file)
    alt Is PDF File
        OCR->>OCR: Extract raw text via Apache PDFBox
    else Is Image File
        OCR->>OCR: Extract raw text via Tess4J Tesseract Engine
    end
    OCR-->>API: Returns Extracted Text String
    API->>Parser: parseTextToDTO(rawText)
    Parser-->>API: Returns CertificateDataDTO
    API->>Service: verifyCertificate(certificateDataDTO)
    Service->>DB: findByRegisterNumber(regNum)
    DB-->>Service: Returns Student Entity
    Service->>Service: Compare Name, Reg, Dept, Degree, Univ, Year
    Service->>Service: Calculate Confidence Score (0 - 100%)
    Service->>DB: Save VerificationHistory Record
    DB-->>Service: Saved VerificationHistory Entity
    Service-->>API: VerificationResponseDto
    API-->>UI: HTTP 200 OK + VerificationResponseDto JSON
    UI-->>User: Renders Status Badge, Confidence Bar & Metadata
```
