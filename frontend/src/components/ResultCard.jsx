import React from 'react';
import { useNavigate } from 'react-router-dom';
import { CheckCircle2, XCircle, Printer, Building2, Award, FileText, ArrowLeft } from 'lucide-react';

export default function ResultCard({ result }) {
  const navigate = useNavigate();

  if (!result) return null;

  const {
    status,
    valid,
    fileName,
    message,
    confidenceScore,
    verifiedAt,
    remarks,
    matchedStudent,
    matchedCertificate,
    extractedData,
  } = result;

  const isValid = valid === true || status === 'VALID' || status === 'VERIFIED';
  const score = typeof confidenceScore === 'number' ? confidenceScore : (isValid ? 85.0 : 0.0);
  const displayFileName = fileName || extractedData?.fileName || 'Uploaded Academic Document';

  const handlePrint = () => {
    window.print();
  };

  return (
    <div className="card border-0 shadow-lg rounded-4 overflow-hidden mb-5">
      {/* Top Main Result Banner */}
      <div className={`p-4 text-white p-md-5 ${isValid ? 'bg-success' : 'bg-danger'}`}>
        <div className="d-flex align-items-center gap-3 mb-3">
          {isValid ? (
            <CheckCircle2 size={48} className="flex-shrink-0" />
          ) : (
            <XCircle size={48} className="flex-shrink-0" />
          )}
          <div>
            <h1 className="fw-bold display-6 mb-1">
              {isValid ? '✅ VALID DOCUMENT' : '❌ INVALID DOCUMENT'}
            </h1>
            <h5 className="mb-0 opacity-90">
              {message || (isValid ? 'Academic document is valid' : 'Academic document is invalid')}
            </h5>
          </div>
        </div>

        <div className="d-flex flex-wrap gap-3 align-items-center pt-3 border-top border-white border-opacity-25 mt-3">
          <div>
            <span className="opacity-75 small">File Name: </span>
            <strong className="text-white">{displayFileName}</strong>
          </div>
          <div>
            <span className="opacity-75 small">• Verification Status: </span>
            <span className="badge bg-white text-dark fw-bold px-3 py-1 ms-1">
              {status || (isValid ? 'VALID' : 'INVALID')}
            </span>
          </div>
          <div>
            <span className="opacity-75 small">• Match Confidence Score: </span>
            <strong className="text-white">{score.toFixed(1)}%</strong>
          </div>
        </div>
      </div>

      <div className="card-body p-4 p-md-5">
        {/* Verification Timestamp & Evaluation Context */}
        <div className="d-flex justify-content-between align-items-center mb-4 flex-wrap gap-2 pb-3 border-bottom">
          <div>
            <span className="text-muted small">Verified At: </span>
            <strong className="text-dark">{new Date(verifiedAt || Date.now()).toLocaleString()}</strong>
          </div>
          <span className="badge bg-light text-secondary border px-3 py-2">
            Official Academic Database Verification
          </span>
        </div>

        {/* Remarks & Analysis Breakdown */}
        {remarks && (
          <div className="alert alert-light border rounded-3 p-3 mb-4">
            <h6 className="fw-bold mb-1 d-flex align-items-center gap-2 text-dark">
              <FileText size={18} className="text-primary" /> Remarks & Analysis Breakdown
            </h6>
            <p className="mb-0 text-secondary small">{remarks}</p>
          </div>
        )}

        <div className="row g-4 mb-4">
          {/* Matched Database Record Column */}
          <div className="col-md-6">
            <div className="card h-100 border-0 bg-light rounded-3 p-4">
              <h5 className="fw-bold text-primary mb-3 d-flex align-items-center gap-2 border-bottom pb-2">
                <Building2 size={20} /> Trusted Database Record
              </h5>
              {matchedStudent ? (
                <div className="d-flex flex-column gap-2 text-dark">
                  <div><strong>Student Name:</strong> {matchedStudent.studentName}</div>
                  <div><strong>Register Number:</strong> <span className="badge bg-primary bg-opacity-10 text-primary">{matchedStudent.registerNumber}</span></div>
                  <div><strong>Degree:</strong> {matchedStudent.degree}</div>
                  <div><strong>Department:</strong> {matchedStudent.department}</div>
                  <div><strong>University:</strong> {matchedStudent.university}</div>
                  <div><strong>Passing Year:</strong> {matchedStudent.passingYear}</div>
                  {matchedCertificate && (
                    <div><strong>Certificate Number:</strong> <span className="badge bg-secondary">{matchedCertificate.certificateNumber}</span></div>
                  )}
                </div>
              ) : (
                <div className="text-muted small py-4 text-center">
                  No matching record found in trusted database.
                </div>
              )}
            </div>
          </div>

          {/* OCR Extracted Data Column */}
          <div className="col-md-6">
            <div className="card h-100 border-0 bg-light rounded-3 p-4">
              <h5 className="fw-bold text-secondary mb-3 d-flex align-items-center gap-2 border-bottom pb-2">
                <Award size={20} /> Extracted Document Data (OCR)
              </h5>
              {extractedData ? (
                <div className="d-flex flex-column gap-2 text-dark">
                  <div><strong>Student Name:</strong> {extractedData.studentName || 'Not Extracted'}</div>
                  <div><strong>Register Number:</strong> <span className="badge bg-dark">{extractedData.registerNumber || 'Not Extracted'}</span></div>
                  <div><strong>Degree:</strong> {extractedData.degree || 'Not Extracted'}</div>
                  <div><strong>Department:</strong> {extractedData.department || 'Not Extracted'}</div>
                  <div><strong>University:</strong> {extractedData.university || 'Not Extracted'}</div>
                  <div><strong>Passing Year:</strong> {extractedData.passingYear || 'Not Extracted'}</div>
                  <div><strong>Certificate Number:</strong> {extractedData.certificateNumber || 'Not Extracted'}</div>
                </div>
              ) : (
                <div className="text-muted small py-4 text-center">
                  OCR document extraction completed.
                </div>
              )}
            </div>
          </div>
        </div>

        {/* Action Buttons */}
        <div className="d-flex flex-wrap gap-3 justify-content-between align-items-center border-top pt-4">
          <button
            onClick={() => navigate('/upload')}
            className="btn btn-primary px-4 py-2 rounded-3 fw-semibold d-flex align-items-center gap-2"
          >
            <ArrowLeft size={18} /> Verify Another Document
          </button>
          <button onClick={handlePrint} className="btn btn-outline-dark px-4 py-2 rounded-3 d-flex align-items-center gap-2">
            <Printer size={18} /> Print Certificate Report
          </button>
        </div>
      </div>
    </div>
  );
}
