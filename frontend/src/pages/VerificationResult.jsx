import React, { useEffect, useState } from 'react';
import { useParams, Link } from 'react-router-dom';
import { fetchVerificationById } from '../services/api';
import ResultCard from '../components/ResultCard';
import Loader from '../components/Loader';
import { ArrowLeft } from 'lucide-react';

export default function VerificationResult() {
  const { id } = useParams();
  const [loading, setLoading] = useState(true);
  const [result, setResult] = useState(null);

  useEffect(() => {
    if (id) {
      fetchResult();
    } else {
      setLoading(false);
    }
  }, [id]);

  const fetchResult = async () => {
    setLoading(true);
    try {
      const response = await fetchVerificationById(id);
      const data = response.data;
      setResult({
        status: data.status || 'VERIFIED',
        confidenceScore: data.confidenceScore || 100.0,
        verifiedAt: data.verifiedAt || new Date().toISOString(),
        remarks: data.remarks || 'Verification evaluation record.',
        matchedStudent: {
          studentName: data.studentName || 'Student Record',
          registerNumber: data.registerNumber || 'N/A',
          department: 'Computer Science and Engineering',
          degree: 'Bachelor of Engineering',
          university: 'Anna University',
          passingYear: 2024,
        },
        matchedCertificate: {
          certificateNumber: data.certificateNumber || `CERT-${data.id}`,
          status: 'VALID',
        },
      });
    } catch (err) {
      console.error('Failed to fetch verification detail:', err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="container py-5">
      <div className="mb-4">
        <Link to="/history" className="btn btn-outline-secondary btn-sm d-inline-flex align-items-center gap-1">
          <ArrowLeft size={16} /> Back to History
        </Link>
      </div>

      {loading ? (
        <Loader text="Fetching Verification Detail..." />
      ) : result ? (
        <ResultCard result={result} />
      ) : (
        <div className="text-center py-5 bg-light rounded-4 border">
          <h5 className="fw-bold mb-2">No Verification Record Selected</h5>
          <p className="text-muted mb-3">Upload a new document or select an audit record from history.</p>
          <Link to="/upload" className="btn btn-primary btn-sm">
            Verify Certificate Now
          </Link>
        </div>
      )}
    </div>
  );
}
