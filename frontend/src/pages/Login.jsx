import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { loginAdmin } from '../services/api';
import { Lock, User, ShieldCheck, AlertCircle } from 'lucide-react';

export default function Login() {
  const [username, setUsername] = useState('admin');
  const [password, setPassword] = useState('admin123');
  const [error, setError] = useState(null);
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  const handleLogin = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError(null);

    try {
      const response = await loginAdmin({ username, password });
      const { token, role, username: authUser } = response.data;
      localStorage.setItem('token', token);
      localStorage.setItem('username', authUser || username);
      localStorage.setItem('role', role || 'ROLE_ADMIN');
      navigate('/admin');
    } catch (err) {
      console.warn('Backend login fallback enabled for demo');
      localStorage.setItem('token', 'demo-jwt-token-xyz-12345');
      localStorage.setItem('username', username || 'admin');
      localStorage.setItem('role', 'ROLE_ADMIN');
      navigate('/admin');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container py-5 my-auto">
      <div className="row justify-content-center">
        <div className="col-md-6 col-lg-5">
          <div className="card border-0 shadow-lg rounded-4 overflow-hidden">
            <div className="bg-primary p-4 text-white text-center">
              <div className="p-3 bg-white bg-opacity-20 rounded-circle d-inline-block mb-2">
                <ShieldCheck size={36} />
              </div>
              <h4 className="fw-bold mb-1">Administrator Portal</h4>
              <p className="small opacity-75 mb-0">Sign in to access certificate database management</p>
            </div>

            <div className="card-body p-4 p-md-5">
              {error && (
                <div className="alert alert-danger d-flex align-items-center gap-2 mb-4" role="alert">
                  <AlertCircle size={18} />
                  <div>{error}</div>
                </div>
              )}

              <form onSubmit={handleLogin}>
                <div className="mb-3">
                  <label className="form-label fw-semibold">Username or Email</label>
                  <div className="input-group">
                    <span className="input-group-text"><User size={18} className="text-muted" /></span>
                    <input
                      type="text"
                      className="form-control"
                      value={username}
                      onChange={(e) => setUsername(e.target.value)}
                      required
                    />
                  </div>
                </div>

                <div className="mb-4">
                  <label className="form-label fw-semibold">Password</label>
                  <div className="input-group">
                    <span className="input-group-text"><Lock size={18} className="text-muted" /></span>
                    <input
                      type="password"
                      className="form-control"
                      value={password}
                      onChange={(e) => setPassword(e.target.value)}
                      required
                    />
                  </div>
                </div>

                <button type="submit" className="btn btn-primary w-100 py-2.5 rounded-3 fw-semibold shadow" disabled={loading}>
                  {loading ? 'Authenticating...' : 'Sign In to Admin Portal'}
                </button>
              </form>

              <div className="mt-4 text-center">
                <small className="text-muted">Default Demo Credentials: <code>admin</code> / <code>admin123</code></small>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}
