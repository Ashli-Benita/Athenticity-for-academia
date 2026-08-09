import { useState } from 'react';
import { verifyCertificateFile } from '../services/api';

export const useUpload = () => {
  const [uploading, setUploading] = useState(false);
  const [progress, setProgress] = useState(0);
  const [result, setResult] = useState(null);
  const [error, setError] = useState(null);

  const uploadAndVerify = async (file) => {
    setUploading(true);
    setProgress(30);
    setError(null);

    try {
      setProgress(60);
      const response = await verifyCertificateFile(file);
      setProgress(100);
      setResult(response.data);
      return response.data;
    } catch (err) {
      setError(err.response?.data?.message || 'File verification failed.');
      throw err;
    } finally {
      setUploading(false);
    }
  };

  const reset = () => {
    setResult(null);
    setError(null);
    setProgress(0);
  };

  return { uploading, progress, result, error, uploadAndVerify, reset };
};
