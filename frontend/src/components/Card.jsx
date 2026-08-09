import React from 'react';

export default function Card({ title, subtitle, children, className = '', headerClass = '', bodyClass = '' }) {
  return (
    <div className={`card border-0 shadow-sm rounded-4 ${className}`}>
      {(title || subtitle) && (
        <div className={`card-header bg-transparent border-0 pt-4 px-4 pb-0 ${headerClass}`}>
          {title && <h5 className="fw-bold mb-1">{title}</h5>}
          {subtitle && <p className="text-muted small mb-0">{subtitle}</p>}
        </div>
      )}
      <div className={`card-body p-4 ${bodyClass}`}>{children}</div>
    </div>
  );
}
