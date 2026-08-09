import React from 'react';
import { Link } from 'react-router-dom';
import { AlertCircle, Home } from 'lucide-react';

export default function NotFound() {
  return (
    <div className="container py-5 text-center my-auto">
      <div className="p-4 bg-danger bg-opacity-10 text-danger rounded-circle d-inline-block mb-3">
        <AlertCircle size={64} />
      </div>
      <h1 className="display-4 fw-bold">404 - Page Not Found</h1>
      <p className="text-muted lead max-w-md mx-auto mb-4">
        The requested page URL could not be found or has been relocated.
      </p>
      <Link to="/" className="btn btn-primary px-4 py-2.5 rounded-3 fw-semibold d-inline-flex align-items-center gap-2">
        <Home size={18} /> Return to Home Page
      </Link>
    </div>
  );
}
