import React from 'react';
import { Trash2, ShieldCheck, AlertCircle, XCircle } from 'lucide-react';

export default function DataTable({ items = [], onDelete }) {
  if (!items || items.length === 0) {
    return (
      <div className="text-center py-5 bg-light rounded-4 border">
        <h6 className="fw-bold text-muted mb-1">No Verification Records Found</h6>
        <p className="small text-muted mb-0">No historical certificate evaluations logged yet.</p>
      </div>
    );
  }

  const renderBadge = (status) => {
    switch (status) {
      case 'VERIFIED':
        return (
          <span className="badge bg-success bg-opacity-10 text-success border border-success border-opacity-25 px-2.5 py-1.5 rounded-pill">
            <ShieldCheck size={14} className="me-1" /> VERIFIED
          </span>
        );
      case 'NEEDS_MANUAL_REVIEW':
      case 'NEEDS MANUAL REVIEW':
      case 'MANUAL REVIEW REQUIRED':
        return (
          <span className="badge bg-warning bg-opacity-10 text-warning border border-warning border-opacity-25 px-2.5 py-1.5 rounded-pill">
            <AlertCircle size={14} className="me-1" /> REVIEW NEEDED
          </span>
        );
      default:
        return (
          <span className="badge bg-danger bg-opacity-10 text-danger border border-danger border-opacity-25 px-2.5 py-1.5 rounded-pill">
            <XCircle size={14} className="me-1" /> NOT VERIFIED
          </span>
        );
    }
  };

  return (
    <div className="table-responsive custom-table border rounded-4 shadow-sm bg-white">
      <table className="table table-hover align-middle mb-0">
        <thead className="table-light">
          <tr>
            <th>ID</th>
            <th>Student</th>
            <th>Register Number</th>
            <th>University</th>
            <th>Status</th>
            <th>Confidence</th>
            <th>Date</th>
            <th className="text-end">Actions</th>
          </tr>
        </thead>
        <tbody>
          {items.map((item) => (
            <tr key={item.id}>
              <td className="fw-bold text-secondary">#{item.id}</td>
              <td className="fw-semibold text-dark">{item.studentName || item.student_name || 'N/A'}</td>
              <td>
                <span className="badge bg-primary bg-opacity-10 text-primary font-monospace">
                  {item.registerNumber || item.register_number || 'N/A'}
                </span>
              </td>
              <td className="text-muted small">{item.university || 'Sample University'}</td>
              <td>{renderBadge(item.status)}</td>
              <td>
                <div className="d-flex align-items-center gap-2">
                  <div className="progress flex-grow-1" style={{ height: '6px', width: '60px' }}>
                    <div
                      className={`progress-bar ${item.confidenceScore >= 80 ? 'bg-success' : item.confidenceScore >= 40 ? 'bg-warning' : 'bg-danger'}`}
                      style={{ width: `${item.confidenceScore}%` }}
                    ></div>
                  </div>
                  <span className="fw-semibold small">{item.confidenceScore?.toFixed(0)}%</span>
                </div>
              </td>
              <td className="text-muted small">
                {new Date(item.verifiedAt || Date.now()).toLocaleDateString('en-US', {
                  month: 'short',
                  day: 'numeric',
                  year: 'numeric',
                })}
              </td>
              <td className="text-end">
                {onDelete && (
                  <button onClick={() => onDelete(item.id)} className="btn btn-sm btn-outline-danger border-0" title="Delete Record">
                    <Trash2 size={16} />
                  </button>
                )}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
