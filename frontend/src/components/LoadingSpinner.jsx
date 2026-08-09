import React from 'react';

export default function LoadingSpinner({ size = 'md', text = 'Loading...' }) {
  const spinnerSize = size === 'sm' ? '1.5rem' : size === 'lg' ? '3.5rem' : '2.5rem';
  return (
    <div className="d-flex flex-column align-items-center justify-content-center p-4">
      <div className="spinner-border text-primary mb-2" style={{ width: spinnerSize, height: spinnerSize }} role="status">
        <span className="visually-hidden">Loading...</span>
      </div>
      {text && <small className="text-muted fw-semibold">{text}</small>}
    </div>
  );
}
