# Class Diagram

```mermaid
classDiagram
    class Student {
        +Long id
        +String studentName
        +String registerNumber
        +String department
        +String degree
        +String university
        +Integer passingYear
        +String email
        +String phone
    }

    class Certificate {
        +Long id
        +String certificateNumber
        +Student student
        +LocalDate issueDate
        +String certificateType
        +String status
    }

    class VerificationHistory {
        +Long id
        +Certificate certificate
        +String status
        +Double confidenceScore
        +LocalDateTime verifiedAt
        +String remarks
        +String verifierName
    }

    class Admin {
        +Long id
        +String username
        +String email
        +String password
        +String role
    }

    class OCRService {
        +extractText(MultipartFile file) String
    }

    class CertificateParser {
        +parseTextToDTO(String rawText) CertificateDataDTO
    }

    class VerificationService {
        +verifyCertificate(CertificateDataDTO dto) VerificationResponseDto
        +verifyData(VerificationRequestDto request) VerificationResponseDto
    }

    class CertificateUploadController {
        +uploadCertificate(MultipartFile file) FileUploadResponseDto
    }

    class VerificationController {
        +verifyCertificate(MultipartFile file) VerificationResponseDto
    }

    class AuthController {
        +login(LoginRequestDto request) AuthResponseDto
        +register(RegisterRequestDTO request) ResponseEntity
    }

    Student "1" -- "*" Certificate : owns
    Certificate "1" -- "*" VerificationHistory : audits
    VerificationController ..> OCRService : uses
    VerificationController ..> CertificateParser : uses
    VerificationController ..> VerificationService : delegates
    CertificateUploadController ..> FileValidationService : validates
```
