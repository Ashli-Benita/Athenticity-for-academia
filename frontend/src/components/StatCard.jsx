import React from 'react';

export default function StatCard({ title, value, icon: Icon, color = 'primary', subtext }) {
  return (
    <div className="card border-0 shadow-sm rounded-4 h-100 hover-lift">
      <div className="card-body p-4">
        <div className="d-flex align-items-center justify-content-between mb-3">
          <span className="text-muted fw-semibold small text-uppercase">{title}</span>
          <div className={`p-2.5 rounded-3 bg-${color} bg-opacity-10 text-${color}`}>
            {Icon && <Icon size={24} />}
          </div>
        </div>
        <h2 className="fw-bold mb-1">{value}</h2>
        {subtext && <small className="text-muted">{subtext}</small>}
      </div>
    </div>
  );
}
