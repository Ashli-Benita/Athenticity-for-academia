import React from 'react';
import { ShieldCheck, Cpu, Database, AlertTriangle, Layers, FileCheck, CheckCircle2 } from 'lucide-react';

export default function About() {
  return (
    <div className="container py-5">
      <div className="text-center max-w-2xl mx-auto mb-5">
        <h2 className="fw-bold">About AI-Powered Academic Authenticity Validator</h2>
        <p className="text-muted fs-5">
          Automated academic credential verification system for hackathon demonstration.
        </p>
      </div>

      {/* Prominent Hackathon Disclaimer */}
      <div className="alert alert-warning border-warning border-opacity-50 bg-warning bg-opacity-10 p-4 rounded-4 mb-5 shadow-sm">
        <div className="d-flex align-items-start gap-3">
          <AlertTriangle size={28} className="text-warning flex-shrink-0 mt-1" />
          <div>
            <h5 className="fw-bold text-dark mb-1">Hackathon Demo Notice & Scope</h5>
            <p className="mb-0 text-dark fw-semibold">
              This hackathon MVP uses trusted sample records. It does not directly access university databases.
            </p>
            <small className="text-muted d-block mt-1">
              OCR technology extracts document contents and compares them against static demo database records. OCR analysis alone does not guarantee a certificate's genuine origin; it verifies text consistency with available records.
            </small>
          </div>
        </div>
      </div>

      <div className="row g-4 mb-5">
        {/* Problem */}
        <div className="col-md-6">
          <div className="card h-100 border-0 shadow-sm rounded-4 p-4">
            <h4 className="fw-bold text-danger mb-3 d-flex align-items-center gap-2">
              <FileCheck size={24} /> Problem Statement
            </h4>
            <p className="text-muted">
              Academic certificate fraud and diploma mills pose significant security and reputation risks to employers, educational institutions, and accreditation boards. Manual verification of degree certificates is slow, error-prone, and resource-intensive.
            </p>
          </div>
        </div>

        {/* Solution */}
        <div className="col-md-6">
          <div className="card h-100 border-0 shadow-sm rounded-4 p-4">
            <h4 className="fw-bold text-success mb-3 d-flex align-items-center gap-2">
              <ShieldCheck size={24} /> Proposed Solution
            </h4>
            <p className="text-muted">
              An intelligent, automated verification pipeline that parses uploaded certificate documents (PDF/PNG/JPG) using OCR, normalizes extracted text fields, and evaluates them against trusted repository data to compute an instant authenticity score.
            </p>
          </div>
        </div>
      </div>

      {/* Deep Dive into OCR & Database Verification */}
      <div className="row g-4 mb-5">
        <div className="col-md-6">
          <div className="card h-100 border-0 shadow-sm rounded-4 p-4">
            <h4 className="fw-bold text-primary mb-3 d-flex align-items-center gap-2">
              <Cpu size={24} /> OCR Engine Technology
            </h4>
            <p className="text-muted small">
              The system processes documents using:
            </p>
            <ul className="text-muted small">
              <li><strong>Apache PDFBox:</strong> Native text stripping for PDF documents, with high-resolution page rendering fallback for scanned PDFs.</li>
              <li><strong>Tesseract OCR (Tess4J):</strong> Optical Character Recognition for image documents (PNG, JPG, JPEG).</li>
              <li><strong>Pattern Matching Parser:</strong> Regular expressions to extract <code>studentName</code>, <code>registerNumber</code>, <code>degree</code>, <code>department</code>, <code>university</code>, <code>passingYear</code>, and <code>certificateNumber</code>.</li>
            </ul>
          </div>
        </div>

        <div className="col-md-6">
          <div className="card h-100 border-0 shadow-sm rounded-4 p-4">
            <h4 className="fw-bold text-info mb-3 d-flex align-items-center gap-2">
              <Database size={24} /> Database Verification Logic
            </h4>
            <p className="text-muted small">
              Extracted fields are compared against MySQL database tables using weighted field matching:
            </p>
            <ul className="text-muted small">
              <li><strong>Student Name (25%):</strong> Normalized fuzzy string match</li>
              <li><strong>Register Number (25%):</strong> Case-insensitive registration lookup</li>
              <li><strong>Department & Degree (30%):</strong> Program & field cross-match</li>
              <li><strong>University & Passing Year (20%):</strong> Institution code & graduation year validation</li>
            </ul>
          </div>
        </div>
      </div>

      {/* Tech Stack Table */}
      <div className="card border-0 shadow-sm rounded-4 p-4 mb-5">
        <h4 className="fw-bold mb-3 d-flex align-items-center gap-2">
          <Layers size={24} className="text-secondary" /> Technology Stack
        </h4>
        <div className="row g-3">
          <div className="col-md-3">
            <div className="p-3 bg-light rounded-3">
              <h6 className="fw-bold text-dark mb-1">Backend</h6>
              <small className="text-muted d-block">Java 25 / Spring Boot 3.5.x</small>
              <small className="text-muted d-block">Spring Web, Data JPA, Validation</small>
            </div>
          </div>
          <div className="col-md-3">
            <div className="p-3 bg-light rounded-3">
              <h6 className="fw-bold text-dark mb-1">Frontend</h6>
              <small className="text-muted d-block">React + Vite</small>
              <small className="text-muted d-block">Axios, React Router, Bootstrap 5</small>
            </div>
          </div>
          <div className="col-md-3">
            <div className="p-3 bg-light rounded-3">
              <h6 className="fw-bold text-dark mb-1">OCR & PDF</h6>
              <small className="text-muted d-block">Tesseract OCR (Tess4J)</small>
              <small className="text-muted d-block">Apache PDFBox 3.0</small>
            </div>
          </div>
          <div className="col-md-3">
            <div className="p-3 bg-light rounded-3">
              <h6 className="fw-bold text-dark mb-1">Database</h6>
              <small className="text-muted d-block">MySQL 8</small>
              <small className="text-muted d-block">Seeded Trusted Demo Records</small>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
