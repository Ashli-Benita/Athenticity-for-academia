# Cloud Deployment & Server Setup Guide

## Overview
Instructions for hosting the **AI-Powered Academic Authenticity Validator** on managed cloud platforms.

---

## 1. Backend Cloud Hosting (Render / AWS Elastic Beanstalk / Azure App Service)

### Deploying to Render:
1. Create a **Web Service** pointing to `backend/Dockerfile`.
2. Set Environment Variables in Render Dashboard:
   - `SPRING_PROFILES_ACTIVE`: `prod`
   - `DB_HOST`: `<Cloud-MySQL-Host>`
   - `DB_PORT`: `3306`
   - `DB_NAME`: `authenticity_db`
   - `DB_USERNAME`: `<Cloud-MySQL-User>`
   - `DB_PASSWORD`: `<Cloud-MySQL-Password>`
   - `JWT_SECRET`: `<Secure-Random-256-Bit-Key>`

---

## 2. Frontend Cloud Hosting (Vercel / Netlify)

### Deploying to Vercel:
1. Connect GitHub repository and select `/frontend` as root directory.
2. Build Settings:
   - **Framework Preset**: Vite
   - **Build Command**: `npm run build`
   - **Output Directory**: `dist`
3. Environment Variables:
   - `VITE_API_URL`: `https://your-backend.onrender.com/api`

---

## 3. Database Cloud Hosting (AWS RDS MySQL / Aiven / PlanetScale)

1. Provision MySQL 8 Instance with SSL enabled.
2. Run `./database/init.sql` script to set up tables and default admin accounts.
3. Update backend environment variables (`DB_HOST`, `DB_USERNAME`, `DB_PASSWORD`).
