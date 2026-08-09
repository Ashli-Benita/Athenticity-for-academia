# Production Deployment Guide

## Overview
This document covers step-by-step instructions for deploying the **AI-Powered Academic Authenticity Validator** application using Docker Compose locally or in production cloud servers (AWS EC2, Azure VM, DigitalOcean).

---

## Prerequisites
- **Docker Engine**: v24.0+
- **Docker Compose**: v2.20+
- **Git**: Installed

---

## Local Docker Deployment

1. **Clone the Repository**:
   ```bash
   git clone https://github.com/organization/academic-authenticity-validator.git
   cd academic-authenticity-validator
   ```

2. **Configure Environment Variables**:
   Create a `.env` file in the root directory:
   ```env
   DB_HOST=mysql
   DB_PORT=3306
   DB_NAME=authenticity_db
   DB_USERNAME=root
   DB_PASSWORD=root_secure_password
   JWT_SECRET=404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970
   ```

3. **Build & Launch Containers**:
   ```bash
   docker compose build --no-cache
   docker compose up -d
   ```

4. **Verify Container Health Status**:
   ```bash
   docker compose ps
   ```

5. **Access Application Endpoints**:
   - **Frontend Web Portal**: [http://localhost](http://localhost)
   - **Backend REST API Health Check**: [http://localhost:8080/api/health](http://localhost:8080/api/health)
   - **MySQL Database Container Port**: `3306`

---

## Database Migrations & Seeding
Database schema creation and initial admin user seeding are automatically executed by MySQL on first startup using `./database/init.sql`.

---

## Logs & Diagnostics
- **View All Logs**:
  ```bash
  docker compose logs -f
  ```
- **View Backend Application Logs**:
  ```bash
  docker compose logs -f backend
  ```
- **View Nginx Access Logs**:
  ```bash
  docker compose logs -f frontend
  ```
