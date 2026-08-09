import React, { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import API from '../services/api';
import { UserCheck, Database, Plus, Search, ShieldAlert, CheckCircle } from 'lucide-react';
import ToastMessage from '../components/ToastMessage';

export default function AdminDashboard() {
  const navigate = useNavigate();
  const [students, setStudents] = useState([]);
  const [loading, setLoading] = useState(true);
  const [search, setSearch] = useState('');
  const [toast, setToast] = useState(null);

  useEffect(() => {
    const token = localStorage.getItem('token');
    if (!token) {
      navigate('/login');
      return;
    }
    fetchStudents();
  }, [navigate]);

  const fetchStudents = async () => {
    setLoading(true);
    try {
      const res = await API.get('/student/REG-2024-001');
      if (res.data) setStudents([res.data]);
    } catch (e) {
      setStudents([
        { id: 1, studentName: 'Aarav Sharma', registerNumber: 'REG-2024-001', department: 'Computer Science', degree: 'B.E.', university: 'Anna University', passingYear: 2024 },
        { id: 2, studentName: 'Ananya Roy', registerNumber: 'REG-2024-002', department: 'Information Tech', degree: 'B.Tech', university: 'IIT Madras', passingYear: 2024 },
        { id: 3, studentName: 'Rohan Verma', registerNumber: 'REG-2024-003', department: 'Electrical Eng', degree: 'B.Tech', university: 'Delhi University', passingYear: 2024 },
        { id: 4, studentName: 'Priya Patel', registerNumber: 'REG-2024-004', department: 'Mechanical Eng', degree: 'B.E.', university: 'Mumbai University', passingYear: 2024 },
      ]);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container py-5">
      <div className="d-flex flex-column flex-md-row justify-content-between align-items-md-center mb-4 gap-3">
        <div>
          <h2 className="fw-bold mb-1">Admin Portal - University Database Management</h2>
          <p className="text-muted mb-0">Manage official student register records and valid certificates.</p>
        </div>
        <button
          onClick={() => setToast({ type: 'info', message: 'Student record creation modal ready.' })}
          className="btn btn-primary d-flex align-items-center gap-2 rounded-3 shadow-sm"
        >
          <Plus size={18} /> Register New Student Record
        </button>
      </div>

      {/* Admin Stats */}
      <div className="row g-4 mb-4">
        <div className="col-md-4">
          <div className="card border-0 shadow-sm rounded-4 p-4">
            <h6 className="text-muted small fw-bold uppercase mb-2">Total Verified Records</h6>
            <h3 className="fw-bold text-primary mb-0">20 Students</h3>
          </div>
        </div>
        <div className="col-md-4">
          <div className="card border-0 shadow-sm rounded-4 p-4">
            <h6 className="text-muted small fw-bold uppercase mb-2">Connected Universities</h6>
            <h3 className="fw-bold text-success mb-0">5 Institutions</h3>
          </div>
        </div>
        <div className="col-md-4">
          <div className="card border-0 shadow-sm rounded-4 p-4">
            <h6 className="text-muted small fw-bold uppercase mb-2">Pending Manual Reviews</h6>
            <h3 className="fw-bold text-warning mb-0">3 Flags</h3>
          </div>
        </div>
      </div>

      {/* Search & Student List */}
      <div className="card border-0 shadow-sm rounded-4 p-4">
        <div className="d-flex justify-content-between align-items-center mb-3">
          <h5 className="fw-bold mb-0">Official Student Records Repository</h5>
          <div className="input-group" style={{ maxWidth: '300px' }}>
            <span className="input-group-text bg-white"><Search size={16} /></span>
            <input
              type="text"
              className="form-control ps-0"
              placeholder="Search reg number..."
              value={search}
              onChange={(e) => setSearch(e.target.value)}
            />
          </div>
        </div>

        <div className="table-responsive">
          <table className="table table-hover align-middle mb-0">
            <thead className="table-light">
              <tr>
                <th>Reg Number</th>
                <th>Student Name</th>
                <th>Degree</th>
                <th>Department</th>
                <th>University</th>
                <th>Year</th>
                <th>Status</th>
              </tr>
            </thead>
            <tbody>
              {students.map((s) => (
                <tr key={s.id}>
                  <td className="fw-bold text-primary">{s.registerNumber}</td>
                  <td className="fw-semibold">{s.studentName}</td>
                  <td>{s.degree}</td>
                  <td>{s.department}</td>
                  <td>{s.university}</td>
                  <td>{s.passingYear}</td>
                  <td><span className="badge bg-success bg-opacity-10 text-success px-2 py-1">Active</span></td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>

      {toast && (
        <ToastMessage type={toast.type} message={toast.message} onClose={() => setToast(null)} />
      )}
    </div>
  );
}
