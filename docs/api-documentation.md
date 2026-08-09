# API Documentation Specification

## Overview
Base REST URL: `http://localhost:8080/api` (Development) or `/api` (Production Proxy)

---

## 1. Authentication Endpoints

### `POST /api/auth/register`
Creates a new administrator user account.

- **Access Level**: Public
- **Request Body**:
  ```json
  {
    "username": "institution_admin",
    "email": "admin@university.edu",
    "password": "SecurePassword123"
  }
  ```
- **Response `201 Created`**:
  ```json
  {
    "message": "User registered successfully",
    "username": "institution_admin"
  }
  ```
- **Status Codes**: `201 Created`, `400 Bad Request`

---

### `POST /api/auth/login`
Authenticates user credentials and yields a signed JWT token.

- **Access Level**: Public
- **Request Body**:
  ```json
  {
    "username": "admin",
    "password": "admin123"
  }
  ```
- **Response `200 OK`**:
  ```json
  {
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "tokenType": "Bearer",
    "username": "admin",
    "email": "admin@authenticity.val",
    "role": "ROLE_ADMIN"
  }
  ```
- **Status Codes**: `200 OK`, `401 Unauthorized`

---

## 2. Certificate Processing Endpoints

### `POST /api/upload`
Uploads certificate document to server file storage.

- **Access Level**: Public
- **Content-Type**: `multipart/form-data`
- **Form Data**:
  - `file`: Binary certificate file (`.pdf`, `.png`, `.jpg`, `.jpeg`, max 10MB)
- **Response `201 Created`**:
  ```json
  {
    "fileName": "a1b2c3d4_degree.pdf",
    "fileDownloadUri": "/api/certificates/download/a1b2c3d4_degree.pdf",
    "fileType": "application/pdf",
    "size": 154200
  }
  ```
- **Status Codes**: `201 Created`, `400 Bad Request`

---

### `POST /api/verify`
Executes end-to-end OCR extraction, student matching, and authenticity scoring.

- **Access Level**: Public
- **Content-Type**: `multipart/form-data`
- **Form Data**:
  - `file`: Binary certificate file (`.pdf`, `.png`, `.jpg`, `.jpeg`)
- **Response `200 OK`**:
  ```json
  {
    "id": 101,
    "status": "VERIFIED",
    "confidenceScore": 100.0,
    "remarks": "Exact Match Found (100.0% confidence score). Verified all 6 parameters successfully.",
    "studentName": "Aarav Sharma",
    "registerNumber": "REG-2024-001",
    "department": "Computer Science and Engineering",
    "degree": "Bachelor of Engineering",
    "university": "Anna University",
    "passingYear": 2024,
    "certificateNumber": "CERT-AU-2024-001",
    "verifiedAt": "2026-08-06T22:15:00"
  }
  ```
- **Status Codes**: `200 OK`, `400 Bad Request`, `500 Internal Server Error`

---

## 3. Verification History Endpoints

### `GET /api/history`
Fetches past verification audit entries sorted by timestamp.

- **Access Level**: Authenticated (`Bearer <Token>`)
- **Response `200 OK`**:
  ```json
  [
    {
      "id": 1,
      "status": "VERIFIED",
      "confidenceScore": 100.0,
      "verifiedAt": "2026-08-06T22:10:00",
      "remarks": "Exact Match Found (100.0% confidence score)."
    }
  ]
  ```
- **Status Codes**: `200 OK`, `401 Unauthorized`

---

### `DELETE /api/admin/history/{id}`
Deletes a verification history audit record.

- **Access Level**: Admin Only (`ROLE_ADMIN`)
- **Response `24 No Content`**
- **Status Codes**: `204 No Content`, `403 Forbidden`, `404 Not Found`
