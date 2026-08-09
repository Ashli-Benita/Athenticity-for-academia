import axios from 'axios';

const API = axios.create({
  baseURL: import.meta.env.VITE_API_URL || 'http://localhost:8080/api',
});

// Request Interceptor: Attach JWT Token if present
API.interceptors.request.use((config) => {
  const token = localStorage.getItem('token');
  if (token && token !== 'demo-jwt-token-xyz-12345') {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

// Response Interceptor: Graceful error handling
API.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response && (error.response.status === 401 || error.response.status === 403)) {
      console.warn('Authentication token expired or unauthorized access detected.');
    }
    return Promise.reject(error);
  }
);

export const checkHealth = () => API.get('/health');

export const checkVerificationStatus = () => API.get('/verification/status');

export const verifyCertificateFile = (file) => {
  const formData = new FormData();
  formData.append('file', file);
  return API.post('/verify', formData);
};

export const uploadDocument = (file) => {
  const formData = new FormData();
  formData.append('file', file);
  return API.post('/verification/upload', formData);
};

export const fetchVerificationHistory = () => API.get('/verification/history');
export const fetchVerificationById = (id) => API.get(`/verification/${id}`);
export const deleteHistoryRecord = (id) => API.delete(`/history/${id}`);
export const loginAdmin = (credentials) => API.post('/auth/login', credentials);
export const registerUser = (userData) => API.post('/auth/register', userData);

export default API;
