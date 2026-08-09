import React, { useState } from 'react';
import { uploadDocument } from '../services/api';
import UploadForm from '../components/UploadForm';
import ResultCard from '../components/ResultCard';
import Loader from '../components/Loader';
import ToastMessage from '../components/ToastMessage';

export default function UploadCertificate() {
  const [loading, setLoading] = useState(false);
  const [result, setResult] = useState(null);
  const [toast, setToast] = useState(null);

  const handleVerify = async (file) => {
    setLoading(true);
    setResult(null);

    try {
      const response = await uploadDocument(file);
      const data = response.data;

      setResult(data);

      const isValid = data.valid === true || data.status === 'VALID' || data.status === 'VERIFIED';
      setToast({
        type: isValid ? 'success' : 'danger',
        message: isValid ? '✅ VALID DOCUMENT: Academic document is valid.' : '❌ INVALID DOCUMENT: Academic document is invalid.',
      });
    } catch (err) {
      console.error('Verification API error:', err);
      let errorMsg = 'Verification failed';
      if (err.response?.data?.message) {
        errorMsg = `❌ Verification failed: ${err.response.data.message}`;
      } else if (typeof err.response?.data === 'string') {
        errorMsg = `❌ Verification failed: ${err.response.data}`;
      } else if (err.message) {
        errorMsg = `❌ Verification failed: ${err.message}`;
      }

      setToast({
        type: 'danger',
        message: errorMsg,
      });
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container py-5">
      <div className="text-center max-w-2xl mx-auto mb-4">
        <h2 className="fw-bold">Certificate & Document Authenticity Verification</h2>
        <p className="text-muted">
          Upload any official degree certificate, transcript, diploma, or document (.pdf, .docx, .txt, .png, .jpg, .jpeg) for text extraction and database match evaluation.
        </p>
      </div>

      <div className="row justify-content-center">
        <div className="col-lg-10">
          <UploadForm onVerify={handleVerify} loading={loading} />

          {loading && <Loader text="VERIFYING DOCUMENT..." />}

          {result && (
            <div className="mt-5">
              <ResultCard result={result} />
            </div>
          )}
        </div>
      </div>

      {toast && (
        <ToastMessage
          type={toast.type}
          message={toast.message}
          onClose={() => setToast(null)}
        />
      )}
    </div>
  );
}
