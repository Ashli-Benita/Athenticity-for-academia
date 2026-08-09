import React from 'react';
import { Link } from 'react-router-dom';
import { ShieldCheck, Heart } from 'lucide-react';

export default function Footer() {
  return (
    <footer className="bg-dark text-white-50 mt-auto py-4 border-top border-secondary border-opacity-25">
      <div className="container">
        <div className="row gy-4">
          <div className="col-lg-5">
            <Link to="/" className="d-flex align-items-center gap-2 text-white text-decoration-none fw-bold mb-2 fs-5">
              <ShieldCheck className="text-primary" size={24} />
              <span>Academic<span className="text-primary">Validator</span></span>
            </Link>
            <p className="small text-muted mb-0">
              AI-Powered Academic Authenticity Validator for verifying university degrees, grade sheets, and transcripts using OCR pattern matching and trusted MySQL database verification algorithms.
            </p>
          </div>
          <div className="col-lg-3 col-6 ms-lg-auto">
            <h6 className="text-white mb-3">Quick Links</h6>
            <ul className="list-unstyled small mb-0">
              <li className="mb-2"><Link to="/upload" className="text-white-50 text-decoration-none hover-white">Verify Certificate</Link></li>
              <li className="mb-2"><Link to="/dashboard" className="text-white-50 text-decoration-none hover-white">Analytics Dashboard</Link></li>
              <li className="mb-2"><Link to="/history" className="text-white-50 text-decoration-none hover-white">Verification History</Link></li>
              <li className="mb-2"><Link to="/about" className="text-white-50 text-decoration-none hover-white">System Architecture</Link></li>
            </ul>
          </div>
          <div className="col-lg-3 col-6">
            <h6 className="text-white mb-3">Security & Legal</h6>
            <ul className="list-unstyled small mb-0">
              <li className="mb-2"><a href="#terms" className="text-white-50 text-decoration-none">Terms of Service</a></li>
              <li className="mb-2"><a href="#privacy" className="text-white-50 text-decoration-none">Privacy Policy</a></li>
              <li className="mb-2"><a href="#api" className="text-white-50 text-decoration-none">REST API Reference</a></li>
              <li className="mb-2"><Link to="/contact" className="text-white-50 text-decoration-none">Institution Portal</Link></li>
            </ul>
          </div>
        </div>
        <hr className="my-4 border-secondary opacity-25" />
        <div className="d-flex flex-column flex-sm-row justify-content-between align-items-center small text-muted">
          <div>&copy; {new Date().getFullYear()} AI-Powered Academic Authenticity Validator. All rights reserved.</div>
          <div className="mt-2 mt-sm-0">
            Engineered with <Heart size={14} className="text-danger mx-1 fill-danger" /> for University Verification
          </div>
        </div>
      </div>
    </footer>
  );
}
