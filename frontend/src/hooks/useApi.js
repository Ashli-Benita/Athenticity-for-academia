import { useState, useCallback } from 'react';
import API from '../services/api';

export const useApi = () => {
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(null);

  const request = useCallback(async (apiCall) => {
    setLoading(true);
    setError(null);
    try {
      const response = await apiCall();
      setLoading(false);
      return response.data;
    } catch (err) {
      setLoading(false);
      const errMsg = err.response?.data?.message || err.message || 'An API error occurred.';
      setError(errMsg);
      throw err;
    }
  }, []);

  return { loading, error, request };
};
