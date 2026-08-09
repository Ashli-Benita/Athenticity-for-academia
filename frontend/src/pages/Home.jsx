import React from 'react';
import { Link } from 'react-router-dom';
import { ShieldCheck, Cpu, Database, ArrowRight, Sparkles, CheckCircle2, History as HistoryIcon, FileSearch } from 'lucide-react';

export default function Home() {
  return (
    <div>
      {/* Hero Section */}
      <section className="hero-banner text-center text-lg-start py-5">
        <div className="container position-relative" style={{ zIndex: 2 }}>
          <div className="row align-items-center gy-5">
            <div className="col-lg-6">
              <span className="badge bg-primary bg-opacity-25 text-primary border border-primary border-opacity-25 px-3 py-2 rounded-pill mb-3 d-inline-flex align-items-center">
                <Sparkles size={14} className="me-1" /> Hackathon Demo Edition
              </span>
              <h1 className="display-4 fw-extrabold mb-3 text-dark">
                AI-Powered Academic <span className="gradient-text">Authenticity Validator</span>
              </h1>
              <p className="lead text-secondary mb-4 fs-5">
                Upload an academic certificate and compare its extracted information with trusted sample records.
              </p>
              
              <div className="d-flex flex-wrap gap-3 justify-content-center justify-content-lg-start mb-4">
                <Link to="/upload" className="btn btn-primary btn-lg px-4 py-3 rounded-3 fw-semibold shadow-lg d-flex align-items-center gap-2">
                  Verify Certificate <ArrowRight size={20} />
                </Link>
                <Link to="/history" className="btn btn-outline-secondary btn-lg px-4 py-3 rounded-3 fw-semibold d-flex align-items-center gap-2">
                  <HistoryIcon size={20} /> View History
                </Link>
              </div>

              <div className="alert alert-info border-info border-opacity-25 bg-info bg-opacity-10 rounded-3 p-3 text-start mb-0">
                <small className="d-block text-info-emphasis">
                  <strong>Notice:</strong> This demonstration system operates against pre-seeded trusted university records to validate academic credentials.
                </small>
              </div>
            </div>

            <div className="col-lg-6 text-center">
              <div className="glass-card p-4 p-md-5 rounded-4 shadow-lg position-relative bg-white border">
                <div className="p-4 bg-primary bg-opacity-10 rounded-circle d-inline-block mb-3">
                  <ShieldCheck size={72} className="text-primary" />
                </div>
                <h4 className="fw-bold text-dark mb-2">Automated Authenticity Engine</h4>
                <p className="text-muted small mb-4">
                  Multi-field OCR extraction and fuzzy database matching with confidence scoring.
                </p>
                <div className="row g-3 text-center border-top pt-3">
                  <div className="col-4">
                    <h5 className="fw-bold text-primary mb-0">PDF & Img</h5>
                    <small className="text-muted">Supported</small>
                  </div>
                  <div className="col-4">
                    <h5 className="fw-bold text-success mb-0">&lt; 2 Sec</h5>
                    <small className="text-muted">Analysis</small>
                  </div>
                  <div className="col-4">
                    <h5 className="fw-bold text-info mb-0">100%</h5>
                    <small className="text-muted">Automated</small>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* Feature Callouts Section */}
      <section className="py-5 bg-light border-top border-bottom">
        <div className="container py-3">
          <div className="text-center max-w-2xl mx-auto mb-5">
            <h2 className="fw-bold">Core Features</h2>
            <p className="text-muted">Key technologies powering academic document verification.</p>
          </div>

          <div className="row g-4">
            {/* Feature 1: OCR */}
            <div className="col-md-4">
              <div className="card h-100 border-0 shadow-sm rounded-4 p-4 text-center hover-lift bg-white">
                <div className="p-3 bg-primary bg-opacity-10 text-primary rounded-3 d-inline-block mx-auto mb-3">
                  <Cpu size={36} />
                </div>
                <h4 className="fw-bold mb-2">OCR Extraction</h4>
                <p className="text-muted small mb-0">
                  Leverages Tesseract OCR and Apache PDFBox to parse text from scanned images and PDFs, extracting key student and certificate parameters.
                </p>
              </div>
            </div>

            {/* Feature 2: Database Verification */}
            <div className="col-md-4">
              <div className="card h-100 border-0 shadow-sm rounded-4 p-4 text-center hover-lift bg-white">
                <div className="p-3 bg-success bg-opacity-10 text-success rounded-3 d-inline-block mx-auto mb-3">
                  <Database size={36} />
                </div>
                <h4 className="fw-bold mb-2">Database Verification</h4>
                <p className="text-muted small mb-0">
                  Cross-checks extracted parameters against trusted sample university database tables using weighted field comparison logic.
                </p>
              </div>
            </div>

            {/* Feature 3: Instant Result */}
            <div className="col-md-4">
              <div className="card h-100 border-0 shadow-sm rounded-4 p-4 text-center hover-lift bg-white">
                <div className="p-3 bg-warning bg-opacity-10 text-warning rounded-3 d-inline-block mx-auto mb-3">
                  <CheckCircle2 size={36} />
                </div>
                <h4 className="fw-bold mb-2">Instant Result</h4>
                <p className="text-muted small mb-0">
                  Generates an instantaneous verdict categorized as <strong>VERIFIED</strong>, <strong>NOT VERIFIED</strong>, or <strong>NEEDS MANUAL REVIEW</strong> with detailed confidence breakdown.
                </p>
              </div>
            </div>
          </div>
        </div>
      </section>
    </div>
  );
}
