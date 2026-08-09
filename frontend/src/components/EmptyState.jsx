import React from 'react';
import { FileText } from 'lucide-react';

export default function EmptyState({ title = 'No Data Found', message = 'There are no items to display.', icon: Icon = FileText }) {
  return (
    <div className="text-center py-5 px-4 bg-light rounded-4 border">
      <div className="p-3 bg-white text-muted rounded-circle d-inline-block shadow-sm mb-3">
        <Icon size={36} />
      </div>
      <h6 className="fw-bold text-dark mb-1">{title}</h6>
      <p className="small text-muted mb-0">{message}</p>
    </div>
  );
}
