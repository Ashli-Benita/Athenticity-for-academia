import React, { useState } from 'react';
import { UploadCloud, FileText, CheckCircle, AlertCircle, RefreshCw } from 'lucide-react';

export default function UploadForm({ onVerify, loading }) {
  const [selectedFile, setSelectedFile] = useState(null);
  const [dragActive, setDragActive] = useState(false);
  const [error, setError] = useState(null);

  const allowedTypes = [
    'application/pdf',
    'application/vnd.openxmlformats-officedocument.wordprocessingml.document',
    'text/plain',
    'image/png',
    'image/jpeg',
    'image/jpg'
  ];
  const maxSizeBytes = 10 * 1024 * 1024; // 10MB

  const validateFile = (file) => {
    if (!file) return false;
    const filename = file.name.toLowerCase();
    const hasValidExt = filename.match(/\.(pdf|docx|txt|png|jpe?g)$/i);
    const hasValidType = allowedTypes.includes(file.type);

    if (!hasValidExt && !hasValidType) {
      setError('Invalid file format. Only PDF, DOCX, TXT, PNG, JPG, and JPEG files are supported.');
      return false;
    }
    if (file.size > maxSizeBytes) {
      setError('File size exceeds maximum limit of 10MB.');
      return false;
    }
    setError(null);
    return true;
  };

  const handleFileChange = (e) => {
    if (e.target.files && e.target.files[0]) {
      const file = e.target.files[0];
      if (validateFile(file)) {
        setSelectedFile(file);
      } else {
        setSelectedFile(null);
      }
    }
  };

  const handleDrag = (e) => {
    e.preventDefault();
    e.stopPropagation();
    if (e.type === 'dragenter' || e.type === 'dragover') {
      setDragActive(true);
    } else if (e.type === 'dragleave') {
      setDragActive(false);
    }
  };

  const handleDrop = (e) => {
    e.preventDefault();
    e.stopPropagation();
    setDragActive(false);
    if (e.dataTransfer.files && e.dataTransfer.files[0]) {
      const file = e.dataTransfer.files[0];
      if (validateFile(file)) {
        setSelectedFile(file);
      } else {
        setSelectedFile(null);
      }
    }
  };

  const handleClear = () => {
    setSelectedFile(null);
    setError(null);
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    if (selectedFile && onVerify && !loading) {
      onVerify(selectedFile);
    }
  };

  return (
    <div className="card border-0 shadow-lg rounded-4 overflow-hidden">
      <div className="card-body p-4 p-md-5">
        <h4 className="fw-bold mb-1 text-center">Upload Certificate or Document</h4>
        <p className="text-muted text-center mb-4">
          Select or drag & drop your academic degree certificate, transcript, diploma, or text file (.pdf, .docx, .txt, .png, .jpg)
        </p>

        {error && (
          <div className="alert alert-danger d-flex align-items-center gap-2 mb-4 rounded-3" role="alert">
            <AlertCircle size={18} />
            <div>{error}</div>
          </div>
        )}

        <form onSubmit={handleSubmit}>
          <div
            className={`dropzone-container mb-4 ${dragActive ? 'active' : ''}`}
            onDragEnter={handleDrag}
            onDragLeave={handleDrag}
            onDragOver={handleDrag}
            onDrop={handleDrop}
            onClick={() => !loading && document.getElementById('fileInput').click()}
          >
            <input
              id="fileInput"
              type="file"
              accept=".pdf,.docx,.txt,.png,.jpg,.jpeg"
              className="d-none"
              onChange={handleFileChange}
              disabled={loading}
            />
            {selectedFile ? (
              <div className="d-flex flex-column align-items-center py-3">
                <div className="p-3 bg-primary bg-opacity-10 text-primary rounded-circle mb-3">
                  <FileText size={40} />
                </div>
                <h6 className="fw-bold text-dark mb-1">{selectedFile.name}</h6>
                <span className="badge bg-light text-secondary border px-3 py-1 mb-2">
                  {(selectedFile.size / (1024 * 1024)).toFixed(2)} MB • {selectedFile.type || 'Document'}
                </span>
                <span className="text-success small d-flex align-items-center gap-1">
                  <CheckCircle size={14} /> Ready for verification analysis
                </span>
              </div>
            ) : (
              <div className="d-flex flex-column align-items-center py-4">
                <div className="p-3 bg-primary bg-opacity-10 text-primary rounded-circle mb-3">
                  <UploadCloud size={48} />
                </div>
                <h6 className="fw-bold mb-1">Click to browse or drag & drop file here</h6>
                <p className="text-muted small mb-0">Supports PDF, DOCX, TXT, PNG, JPG files up to 10MB</p>
              </div>
            )}
          </div>

          <div className="d-flex gap-3 justify-content-center">
            {selectedFile && (
              <button
                type="button"
                className="btn btn-outline-secondary px-4 py-2 rounded-3"
                onClick={handleClear}
                disabled={loading}
              >
                Clear File
              </button>
            )}
            <button
              type="submit"
              className="btn btn-primary px-5 py-2 rounded-3 fw-semibold d-flex align-items-center gap-2 shadow"
              disabled={!selectedFile || loading}
            >
              {loading ? (
                <>
                  <RefreshCw className="spin" size={18} /> VERIFYING DOCUMENT...
                </>
              ) : (
                'Run Authenticity Verification'
              )}
            </button>
          </div>
        </form>
      </div>
    </div>
  );
}
