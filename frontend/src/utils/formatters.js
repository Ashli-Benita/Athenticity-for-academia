export const formatDate = (dateString) => {
  if (!dateString) return 'N/A';
  return new Date(dateString).toLocaleDateString('en-US', {
    year: 'numeric',
    month: 'short',
    day: 'numeric',
  });
};

export const formatConfidence = (score) => {
  if (score == null) return '0%';
  return `${Number(score).toFixed(1)}%`;
};
