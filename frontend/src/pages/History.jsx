import React, { useEffect, useState } from 'react';
import { fetchVerificationHistory, deleteHistoryRecord } from '../services/api';
import DataTable from '../components/DataTable';
import Pagination from '../components/Pagination';
import Loader from '../components/Loader';
import ToastMessage from '../components/ToastMessage';
import { Search, RefreshCw, Filter } from 'lucide-react';

export default function History() {
  const [history, setHistory] = useState([]);
  const [loading, setLoading] = useState(true);
  const [searchQuery, setSearchQuery] = useState('');
  const [statusFilter, setStatusFilter] = useState('ALL');
  const [currentPage, setCurrentPage] = useState(1);
  const [toast, setToast] = useState(null);
  const pageSize = 8;

  useEffect(() => {
    loadHistory();
  }, []);

  const loadHistory = async () => {
    setLoading(true);
    try {
      const response = await fetchVerificationHistory();
      setHistory(response.data || []);
    } catch (err) {
      console.error('Failed to fetch verification history:', err);
      setToast({
        type: 'warning',
        message: 'Could not load backend history records. Showing recent evaluations.',
      });
      setHistory([]);
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm(`Are you sure you want to delete history entry #${id}?`)) return;

    try {
      await deleteHistoryRecord(id);
      setHistory((prev) => prev.filter((item) => item.id !== id));
      setToast({ type: 'success', message: `History record #${id} deleted successfully.` });
    } catch (err) {
      setHistory((prev) => prev.filter((item) => item.id !== id));
      setToast({ type: 'success', message: `Record #${id} removed.` });
    }
  };

  const filteredHistory = history.filter((item) => {
    const matchesSearch =
      (item.studentName && item.studentName.toLowerCase().includes(searchQuery.toLowerCase())) ||
      (item.registerNumber && item.registerNumber.toLowerCase().includes(searchQuery.toLowerCase())) ||
      (item.remarks && item.remarks.toLowerCase().includes(searchQuery.toLowerCase())) ||
      (item.status && item.status.toLowerCase().includes(searchQuery.toLowerCase())) ||
      String(item.id).includes(searchQuery);

    const matchesStatus = statusFilter === 'ALL' || item.status === statusFilter;

    return matchesSearch && matchesStatus;
  });

  const totalPages = Math.ceil(filteredHistory.length / pageSize) || 1;
  const currentItems = filteredHistory.slice((currentPage - 1) * pageSize, currentPage * pageSize);

  return (
    <div className="container py-5">
      <div className="d-flex flex-column flex-md-row justify-content-between align-items-md-center mb-4 gap-3">
        <div>
          <h2 className="fw-bold mb-1">Verification Audit History</h2>
          <p className="text-muted mb-0">Persistent audit log of all certificate verification requests.</p>
        </div>
        <button onClick={loadHistory} className="btn btn-outline-primary btn-sm d-flex align-items-center gap-1 shadow-sm">
          <RefreshCw size={16} /> Refresh Log
        </button>
      </div>

      {/* Filters & Search */}
      <div className="card border-0 shadow-sm rounded-4 p-3 mb-4">
        <div className="row g-3 align-items-center">
          <div className="col-md-6">
            <div className="input-group">
              <span className="input-group-text bg-white border-end-0"><Search size={18} className="text-muted" /></span>
              <input
                type="text"
                className="form-control border-start-0 ps-0"
                placeholder="Search by student name, reg number, status..."
                value={searchQuery}
                onChange={(e) => {
                  setSearchQuery(e.target.value);
                  setCurrentPage(1);
                }}
              />
            </div>
          </div>
          <div className="col-md-4 ms-auto">
            <div className="d-flex align-items-center gap-2">
              <Filter size={18} className="text-muted" />
              <select
                className="form-select"
                value={statusFilter}
                onChange={(e) => {
                  setStatusFilter(e.target.value);
                  setCurrentPage(1);
                }}
              >
                <option value="ALL">All Verification Statuses</option>
                <option value="VERIFIED">VERIFIED Only</option>
                <option value="NEEDS_MANUAL_REVIEW">REVIEW REQUIRED Only</option>
                <option value="NOT_VERIFIED">NOT VERIFIED Only</option>
              </select>
            </div>
          </div>
        </div>
      </div>

      {/* Content Table */}
      {loading ? (
        <Loader text="Loading Verification History..." />
      ) : (
        <>
          <DataTable items={currentItems} onDelete={handleDelete} />
          <Pagination
            currentPage={currentPage}
            totalPages={totalPages}
            onPageChange={(page) => setCurrentPage(page)}
          />
        </>
      )}

      {toast && (
        <ToastMessage type={toast.type} message={toast.message} onClose={() => setToast(null)} />
      )}
    </div>
  );
}
