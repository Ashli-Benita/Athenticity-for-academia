# API Design Specification - AI-Powered Academic Authenticity Validator

## Base URL
`http://localhost:8080/api`

---

## 1. Health Check
Returns the current health status of the backend API.

- **Endpoint**: `GET /api/health`
- **Headers**: `Accept: application/json`

### Response (200 OK):
```json
{
  "status": "OK",
  "message": "Academic Authenticity Validator backend is running"
}
```

---

## 2. Verify Certificate Document
Uploads an academic certificate (PDF, PNG, JPG, JPEG) to extract text via OCR and match against trusted database records.

- **Endpoint**: `POST /api/verify`
- **Content-Type**: `multipart/form-data`
- **Request Parameters**:
  - `file`: MultipartFile (max size 10MB)

### Response (200 OK):
```json
{
  "status": "VERIFIED",
  "message": "Certificate matched a trusted sample record",
  "extractedData": {
    "studentName": "John Doe",
    "registerNumber": "REG-2024-001",
    "degree": "Bachelor of Engineering",
    "department": "Computer Science and Engineering",
    "university": "Anna University",
    "passingYear": 2024,
    "certificateNumber": "CERT-2024-001"
  },
  "confidenceScore": 100.0,
  "remarks": "Student Name matched. Register Number matched. Department matched. Degree matched. University matched. Passing Year matched.",
  "studentName": "John Doe",
  "certificateNumber": "CERT-2024-001",
  "verifiedAt": "2026-08-08T11:35:00"
}
```

---

## 3. Get Verification Record by ID
Fetches a specific historical verification audit record by ID.

- **Endpoint**: `GET /api/verification/{id}`
- **Path Parameter**: `id` (Long)

### Response (200 OK):
```json
{
  "id": 1,
  "certificateId": 1,
  "certificateNumber": "CERT-2024-001",
  "studentName": "John Doe",
  "registerNumber": "REG-2024-001",
  "status": "VERIFIED",
  "confidenceScore": 100.0,
  "verifiedAt": "2026-08-01T10:15:00",
  "remarks": "All required fields matched trusted record.",
  "verifierName": "System Automated OCR"
}
```

---

## 4. Get Verification History
Returns all historical verification audit logs.

- **Endpoint**: `GET /api/verification/history`
- **Headers**: `Accept: application/json`

### Response (200 OK):
```json
[
  {
    "id": 1,
    "certificateId": 1,
    "certificateNumber": "CERT-2024-001",
    "studentName": "John Doe",
    "registerNumber": "REG-2024-001",
    "status": "VERIFIED",
    "confidenceScore": 100.0,
    "verifiedAt": "2026-08-01T10:15:00",
    "remarks": "All required fields matched trusted record.",
    "verifierName": "System Automated OCR"
  }
]
```
