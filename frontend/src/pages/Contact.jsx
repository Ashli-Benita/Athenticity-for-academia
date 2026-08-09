import React, { useState } from 'react';
import { Mail, Phone, MapPin, Send, CheckCircle2 } from 'lucide-react';

export default function Contact() {
  const [submitted, setSubmitted] = useState(false);
  const [formData, setFormData] = useState({ name: '', email: '', institution: '', message: '' });

  const handleSubmit = (e) => {
    e.preventDefault();
    setSubmitted(true);
  };

  return (
    <div className="container py-5">
      <div className="text-center max-w-2xl mx-auto mb-5">
        <h2 className="fw-bold">University & Institution Contact Portal</h2>
        <p className="text-muted">Connect with our engineering team to integrate your university student record database.</p>
      </div>

      <div className="row g-4 justify-content-center">
        <div className="col-lg-5">
          <div className="card border-0 shadow-sm rounded-4 p-4 h-100 bg-primary text-white">
            <h4 className="fw-bold mb-4">Institutional Onboarding</h4>
            <p className="opacity-75 mb-4">
              We partner with universities, state examination boards, and educational accreditation councils to enable automated degree verification.
            </p>
            <div className="d-flex flex-column gap-3 mt-auto">
              <div className="d-flex align-items-center gap-3">
                <div className="p-2 bg-white bg-opacity-20 rounded-3"><Mail size={20} /></div>
                <div>support@authenticity.val</div>
              </div>
              <div className="d-flex align-items-center gap-3">
                <div className="p-2 bg-white bg-opacity-20 rounded-3"><Phone size={20} /></div>
                <div>+1 (800) 555-VALID</div>
              </div>
              <div className="d-flex align-items-center gap-3">
                <div className="p-2 bg-white bg-opacity-20 rounded-3"><MapPin size={20} /></div>
                <div>Academic Verification Hub, Tech Park</div>
              </div>
            </div>
          </div>
        </div>

        <div className="col-lg-6">
          <div className="card border-0 shadow-sm rounded-4 p-4 p-md-5">
            {submitted ? (
              <div className="text-center py-4">
                <div className="p-3 bg-success bg-opacity-10 text-success rounded-circle d-inline-block mb-3">
                  <CheckCircle2 size={48} />
                </div>
                <h4 className="fw-bold mb-2">Message Sent Successfully!</h4>
                <p className="text-muted small">Our technical team will respond to your institution query within 24 hours.</p>
              </div>
            ) : (
              <form onSubmit={handleSubmit}>
                <div className="mb-3">
                  <label className="form-label fw-semibold">Full Name</label>
                  <input
                    type="text"
                    className="form-control"
                    required
                    value={formData.name}
                    onChange={(e) => setFormData({ ...formData, name: e.target.value })}
                  />
                </div>
                <div className="mb-3">
                  <label className="form-label fw-semibold">Work Email</label>
                  <input
                    type="email"
                    className="form-control"
                    required
                    value={formData.email}
                    onChange={(e) => setFormData({ ...formData, email: e.target.value })}
                  />
                </div>
                <div className="mb-3">
                  <label className="form-label fw-semibold">University / Organization</label>
                  <input
                    type="text"
                    className="form-control"
                    required
                    value={formData.institution}
                    onChange={(e) => setFormData({ ...formData, institution: e.target.value })}
                  />
                </div>
                <div className="mb-4">
                  <label className="form-label fw-semibold">Inquiry Details</label>
                  <textarea
                    className="form-control"
                    rows="4"
                    required
                    value={formData.message}
                    onChange={(e) => setFormData({ ...formData, message: e.target.value })}
                  ></textarea>
                </div>
                <button type="submit" className="btn btn-primary w-100 py-2.5 rounded-3 fw-semibold d-flex align-items-center justify-content-center gap-2">
                  <Send size={18} /> Submit Institutional Inquiry
                </button>
              </form>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}
