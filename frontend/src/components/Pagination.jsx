import React from 'react';
import { ChevronLeft, ChevronRight } from 'lucide-react';

export default function Pagination({ currentPage, totalPages, onPageChange }) {
  if (totalPages <= 1) return null;

  const pages = Array.from({ length: totalPages }, (_, i) => i + 1);

  return (
    <nav className="d-flex justify-content-center mt-4">
      <ul className="pagination pagination-sm gap-1">
        <li className={`page-item ${currentPage === 1 ? 'disabled' : ''}`}>
          <button className="page-item-btn btn btn-outline-secondary btn-sm" onClick={() => onPageChange(currentPage - 1)}>
            <ChevronLeft size={16} />
          </button>
        </li>
        {pages.map((p) => (
          <li key={p} className="page-item">
            <button
              className={`btn btn-sm ${p === currentPage ? 'btn-primary' : 'btn-outline-secondary'}`}
              onClick={() => onPageChange(p)}
            >
              {p}
            </button>
          </li>
        ))}
        <li className={`page-item ${currentPage === totalPages ? 'disabled' : ''}`}>
          <button className="page-item-btn btn btn-outline-secondary btn-sm" onClick={() => onPageChange(currentPage + 1)}>
            <ChevronRight size={16} />
          </button>
        </li>
      </ul>
    </nav>
  );
}
