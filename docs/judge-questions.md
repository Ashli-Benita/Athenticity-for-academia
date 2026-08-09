# Technical & Architectural Q&A Guide (30 Questions)

### Q1: Why did you choose Java Spring Boot for the backend?
**Answer**: Spring Boot 3.5.x offers enterprise-grade dependency injection, robust security modules (Spring Security 6), native ORM integration (Spring Data JPA), and high-throughput concurrency required for production applications.

### Q2: Why use Optical Character Recognition (OCR) instead of manual data entry?
**Answer**: OCR eliminates manual typing overhead, reduces verification turnaround from days to milliseconds, and prevents human typographic errors during audit checks.

### Q3: Why combine Apache PDFBox and Tess4J Tesseract?
**Answer**: Apache PDFBox provides lightweight native text extraction for vector-based PDF documents without heavy CPU overhead, while Tess4J Tesseract handles scanned image formats (`.png`, `.jpg`, `.jpeg`).

### Q4: How is the confidence score calculated?
**Answer**: Using a weighted multi-factor scoring model: Student Name (25%), Register Number (25%), Department (15%), Degree (15%), University (10%), Passing Year (10%).

### Q5: How does the system handle subtle typos in student names?
**Answer**: Name matching uses fuzzy string similarity comparison algorithms rather than strict character equality.

### Q6: How does the system detect fraudulent certificates?
**Answer**: If a certificate contains an unrecorded registration number, mismatched student name, or altered passing year, the calculated confidence score drops below 50%, assigning a status of `NOT VERIFIED`.

### Q7: Why did you choose MySQL as the primary database?
**Answer**: MySQL 8.0 provides strong ACID compliance, relational integrity with foreign keys, index optimization, and high availability in enterprise production environments.

### Q8: How is state managed between the frontend and backend?
**Answer**: Through stateless JSON Web Tokens (JWT) passed via HTTP `Authorization: Bearer <token>` request headers.

### Q9: How are passwords secured in the database?
**Answer**: Passwords are encrypted using salted `BCryptPasswordEncoder` hashes. Plaintext passwords are never stored.

### Q10: How do you prevent unauthorized API access?
**Answer**: Protected REST endpoints (`/api/admin/**`, `/api/history`) are guarded by Spring Security filter chains verifying JWT signature validity and user roles.

### Q11: What file upload constraints are enforced?
**Answer**: Maximum file size is strictly capped at 10MB, and extensions are validated against `.pdf`, `.png`, `.jpg`, and `.jpeg`.

### Q12: How does the application handle unexpected runtime failures?
**Answer**: A `@ControllerAdvice` global exception handler intercepts runtime exceptions and maps them to standardized `ErrorResponseDTO` JSON objects.

### Q13: How is the frontend application structured?
**Answer**: Built with React 19 and Vite using component-driven architecture, custom React hooks (`useApi`, `useUpload`), and `AuthContext` state management.

### Q14: How is responsive web design implemented?
**Answer**: Through Bootstrap 5's mobile-first flexbox grid system supporting device viewports from 320px to 1440px+.

### Q15: How do you handle CORS policy restrictions?
**Answer**: Spring Security configures a `CorsConfigurationSource` bean explicitly permitting origins like `http://localhost:5173` with allowed headers and methods.

### Q16: How is database initialization handled in Docker?
**Answer**: The `database/init.sql` script is mounted to `/docker-entrypoint-initdb.d/init.sql` inside the MySQL 8 container for automated execution on first startup.

### Q17: How is production logging configured?
**Answer**: Logs are output to `logs/academic-validator.log` with parameterized threshold levels (`WARN` for root, `INFO` for application code).

### Q18: What is the purpose of Nginx in the Docker setup?
**Answer**: Nginx serves compiled static React assets and reverse-proxies API requests (`/api/*`) to the backend container on port 8080.

### Q19: Can this system scale to handle millions of records?
**Answer**: Yes. The database schema includes unique indexes on `register_number` and `certificate_number`, while Spring Data JPA enables batch fetching and connection pooling.

### Q20: How are audit logs stored?
**Answer**: Every verification transaction creates an entry in `verification_history` recording confidence scores, timestamps, verifier identity, and system remarks.

### Q21: What is the threshold for a `VERIFIED` status?
**Answer**: Total weighted confidence score must be &ge; 85.0%.

### Q22: What happens when a certificate scores between 50% and 84%?
**Answer**: It is flagged as `NEEDS MANUAL REVIEW` for administrative inspection.

### Q23: How do you prevent SQL injection attacks?
**Answer**: Spring Data JPA utilizes parameterized JDBC queries (`PreparedStatement`), eliminating SQL string concatenation.

### Q24: How do you prevent XSS vulnerabilities in the frontend?
**Answer**: React automatically sanitizes JSX string expressions prior to rendering content to the DOM.

### Q25: Why use Vite instead of Create React App?
**Answer**: Vite provides instant server start, fast Hot Module Replacement (HMR), and lightweight Rollup production builds.

### Q26: What role does `CustomUserDetailsService` play?
**Answer**: It bridges Spring Security with `AdminRepository` to load user details and granted authorities during sign-in authentication.

### Q27: How can institutions integrate their existing student databases?
**Answer**: The system provides REST endpoints (`POST /api/student`) and supports batch database migration scripts.

### Q28: How is CORS secured in production?
**Answer**: Allowed origin patterns are restricted to explicit institutional domain names via environment variables.

### Q29: What future AI/ML improvements are planned?
**Answer**: Implementing computer vision models for detecting digitally manipulated image regions and signature verification.

### Q30: How is the application deployed?
**Answer**: Via `docker-compose.yml` orchestrating MySQL 8, Spring Boot Backend, and Nginx Frontend containers with automated health checks.
