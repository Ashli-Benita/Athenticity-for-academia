# Project Abstract

## Title
AI-Powered Academic Authenticity Validator

## Executive Abstract
Academic credential fraud poses significant administrative and financial challenges for educational institutions, employers, and background verification agencies worldwide. This project presents the **AI-Powered Academic Authenticity Validator**, a full-stack automated platform designed to verify academic certificates efficiently and accurately.

By combining Optical Character Recognition (OCR) engines (**Apache PDFBox** and **Tess4J Tesseract**) with a **Spring Boot 3.5.x** backend and a **React 19** frontend, the system automatically extracts metadata—including student name, registration number, degree title, department, issuing university, and year of passing—from uploaded PDF and image documents.

The extracted parameters are processed through a **weighted confidence scoring algorithm** that compares values against institutional database records. Certificates achieving a score of 85% or higher receive a status of `VERIFIED`, scores between 50% and 84% trigger `MANUAL REVIEW`, and scores below 50% yield a status of `NOT VERIFIED`. The system incorporates **Spring Security 6** with **JWT authentication** for administrative role management, and is containerized via **Docker Compose** for seamless cloud deployment.
