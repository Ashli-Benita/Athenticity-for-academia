import React, { useState, useEffect } from 'react';
import { Link, useNavigate, useLocation } from 'react-router-dom';
import { ShieldCheck, LogOut, UserCheck } from 'lucide-react';

export default function Navbar() {
  const navigate = useNavigate();
  const location = useLocation();
  const [token, setToken] = useState(localStorage.getItem('token'));
  const [username, setUsername] = useState(localStorage.getItem('username'));

  useEffect(() => {
    setToken(localStorage.getItem('token'));
    setUsername(localStorage.getItem('username'));
  }, [location]);

  const handleLogout = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('username');
    localStorage.removeItem('role');
    setToken(null);
    setUsername(null);
    navigate('/login');
  };

  return (
    <nav className="navbar navbar-expand-lg sticky-top navbar-dark bg-dark shadow-sm">
      <div className="container">
        <Link className="navbar-brand d-flex align-items-center gap-2 fw-bold text-primary-gradient" to="/">
          <ShieldCheck className="text-primary" size={28} />
          <span>Academic<span className="text-primary">Validator</span></span>
        </Link>
        <button
          className="navbar-toggler"
          type="button"
          data-bs-toggle="collapse"
          data-bs-target="#navbarNav"
          aria-controls="navbarNav"
          aria-expanded="false"
          aria-label="Toggle navigation"
        >
          <span className="navbar-toggler-icon"></span>
        </button>
        <div className="collapse navbar-collapse" id="navbarNav">
          <ul className="navbar-nav me-auto mb-2 mb-lg-0 ms-lg-4">
            <li className="nav-item">
              <Link className={`nav-link ${location.pathname === '/' ? 'active fw-semibold' : ''}`} to="/">Home</Link>
            </li>
            <li className="nav-item">
              <Link className={`nav-link ${location.pathname === '/upload' ? 'active fw-semibold' : ''}`} to="/upload">Verify Certificate</Link>
            </li>
            <li className="nav-item">
              <Link className={`nav-link ${location.pathname === '/dashboard' ? 'active fw-semibold' : ''}`} to="/dashboard">Dashboard</Link>
            </li>
            <li className="nav-item">
              <Link className={`nav-link ${location.pathname === '/history' ? 'active fw-semibold' : ''}`} to="/history">History</Link>
            </li>
            <li className="nav-item">
              <Link className={`nav-link ${location.pathname === '/about' ? 'active fw-semibold' : ''}`} to="/about">About</Link>
            </li>
            <li className="nav-item">
              <Link className={`nav-link ${location.pathname === '/contact' ? 'active fw-semibold' : ''}`} to="/contact">Contact</Link>
            </li>
          </ul>
          <div className="d-flex align-items-center gap-2">
            {token ? (
              <>
                <Link to="/admin" className="btn btn-outline-light btn-sm d-flex align-items-center gap-1 me-2">
                  <UserCheck size={16} /> Admin Portal ({username || 'Admin'})
                </Link>
                <button onClick={handleLogout} className="btn btn-danger btn-sm d-flex align-items-center gap-1">
                  <LogOut size={16} /> Logout
                </button>
              </>
            ) : (
              <Link to="/login" className="btn btn-primary btn-sm px-3">
                Admin Login
              </Link>
            )}
          </div>
        </div>
      </div>
    </nav>
  );
}
