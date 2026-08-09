import React from 'react';

export default function Loader({ text = 'Analyzing Certificate Document...' }) {
  return (
    <div className="d-flex flex-column align-items-center justify-content-center py-5">
      <div className="spinner-border text-primary mb-3" style={{ width: '3rem', height: '3rem' }} role="status">
        <span className="visually-hidden">Loading...</span>
      </div>
      <h6 className="text-secondary fw-semibold mb-1">{text}</h6>
      <small className="text-muted">Performing OCR text extraction & database record matching</small>
    </div>
  );
}
