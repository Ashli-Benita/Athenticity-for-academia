# Testing & Quality Assurance Documentation

## Testing Matrix & Results

All automated test suites executed with **0 Failures, 0 Errors**.

| Test ID | Test Scenario | Inputs / Context | Expected Result | Actual Result | Status |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **TC001** | Valid Certificate Verification | Standard PDF Degree Certificate (`REG-2024-001`) | Return `VERIFIED` with `100.0%` score | `VERIFIED` (100.0% score) | **PASSED** |
| **TC002** | Invalid Certificate Verification | Sample PDF with unrecorded Reg No (`REG-9999-999`) | Return `NOT VERIFIED` with `0.0%` score | `NOT VERIFIED` (0.0% score) | **PASSED** |
| **TC003** | Unsupported File Extension Upload | Text file (`certificate.txt`) | Throw `FileStorageException` with 400 error | HTTP 400 Bad Request | **PASSED** |
| **TC004** | Large File Exceeding Size Limit | 15MB PDF file | Block upload with size restriction alert | HTTP 400 Bad Request | **PASSED** |
| **TC005** | JWT Sign-In Authentication | Username `admin` & Password `admin123` | Return HTTP 200 OK & Bearer JWT Token | HTTP 200 OK & Token | **PASSED** |

---

## Unit Testing Execution Commands

### Run Backend Unit & Integration Tests:
```bash
cd backend
mvn clean test
```

### Run Frontend Production Bundle Test:
```bash
cd frontend
npm run build
```
