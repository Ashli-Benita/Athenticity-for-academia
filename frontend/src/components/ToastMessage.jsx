import React from 'react';
import { AlertCircle, CheckCircle2, Info, X } from 'lucide-react';

export default function ToastMessage({ type = 'info', message, onClose }) {
  if (!message) return null;

  const bgClasses = {
    success: 'bg-success text-white',
    danger: 'bg-danger text-white',
    warning: 'bg-warning text-dark',
    info: 'bg-info text-dark',
  };

  const icons = {
    success: <CheckCircle2 size={18} />,
    danger: <AlertCircle size={18} />,
    warning: <AlertCircle size={18} />,
    info: <Info size={18} />,
  };

  return (
    <div className={`toast show align-items-center ${bgClasses[type]} border-0 shadow-lg position-fixed bottom-0 end-0 m-4`} role="alert" style={{ zIndex: 1080 }}>
      <div className="d-flex">
        <div className="toast-body d-flex align-items-center gap-2">
          {icons[type]}
          <span>{message}</span>
        </div>
        {onClose && (
          <button type="button" className="btn-close me-2 m-auto" onClick={onClose}></button>
        )}
      </div>
    </div>
  );
}
