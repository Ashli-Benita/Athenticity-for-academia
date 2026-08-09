# 5-Minute Live Demonstration Script

## Step 1: System Introduction (0:00 - 0:30)
- "Good morning/afternoon. Today we present the AI-Powered Academic Authenticity Validator—an automated software system that eliminates credential fraud using OCR and intelligent database matching."

## Step 2: User Sign-In (0:30 - 1:00)
- Navigate to `/login`.
- Enter credentials (`username: admin`, `password: admin123`).
- Highlight JWT token reception and stateful session preservation across navigation.

## Step 3: Certificate Upload (1:00 - 1:45)
- Navigate to `/upload`.
- Drag and drop degree certificate document `sample_degree.pdf` into the upload zone.
- Demonstrate client-side file extension and size validation.

## Step 4: OCR Extraction & Parser (1:45 - 2:30)
- Click **"Verify Certificate"**.
- Explain the background pipeline: PDFBox/Tess4J text extraction followed by regex pattern matching for student register number (`REG-2024-001`).

## Step 5: Verification Result Card (2:30 - 3:15)
- Review the generated result card:
  - **Status**: `VERIFIED` (Green Badge)
  - **Confidence Score**: `100.0%`
  - **Match Breakdown**: Name, Register Number, Department, Degree, University, Year verified.

## Step 6: Analytics Dashboard (3:15 - 3:45)
- Navigate to `/dashboard`.
- Point out real-time telemetry metrics: Total Verifications, Verified Count, Failed Count, and Average Score.

## Step 7: Verification History & Search (3:45 - 4:30)
- Navigate to `/history`.
- Demonstrate live search filtering by student name or register number.

## Step 8: Admin Control & Logout (4:30 - 5:00)
- Show administrative audit deletion feature.
- Log out of session and conclude demonstration.
