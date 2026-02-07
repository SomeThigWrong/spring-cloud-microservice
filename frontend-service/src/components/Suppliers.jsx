import React, { useState, useEffect } from 'react';
import Navbar from './Navbar';
import LeftSidebar from './LeftSidebar';
import { supplierAPI } from '../services/api';
import './Orders.css';

function Suppliers({ user, onLogout }) {
  const [suppliers, setSuppliers] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [showCreateForm, setShowCreateForm] = useState(false);
  const [editingId, setEditingId] = useState(null);
  const [formData, setFormData] = useState({
    supplierCode: '',
    supplierName: ''
  });

  useEffect(() => {
    fetchSuppliers();
  }, []);

  const fetchSuppliers = async () => {
    try {
      setLoading(true);
      const response = await supplierAPI.getAllSuppliers();
      setSuppliers(response.data);
      setError('');
    } catch (err) {
      setError('Failed to load suppliers. Make sure the service is running.');
      console.error('Error fetching suppliers:', err);
    } finally {
      setLoading(false);
    }
  };

  const handleInputChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editingId) {
        await supplierAPI.updateSupplier(editingId, formData);
        setError('Supplier updated successfully!');
      } else {
        await supplierAPI.createSupplier(formData);
        setError('Supplier created successfully!');
      }
      resetForm();
      fetchSuppliers();
    } catch (err) {
      setError('Failed to save supplier: ' + (err.response?.data?.message || err.message));
    }
  };

  const handleEdit = (supplier) => {
    setEditingId(supplier.supplierId);
    setFormData({
      supplierCode: supplier.supplierCode,
      supplierName: supplier.supplierName
    });
    setShowCreateForm(true);
  };

  const handleDelete = async (supplierId) => {
    if (window.confirm('Are you sure you want to delete this supplier?')) {
      try {
        await supplierAPI.deleteSupplier(supplierId);
        fetchSuppliers();
        setError('Supplier deleted successfully!');
      } catch (err) {
        setError('Failed to delete supplier');
      }
    }
  };

  const resetForm = () => {
    setShowCreateForm(false);
    setEditingId(null);
    setFormData({
      supplierCode: '',
      supplierName: ''
    });
  };

  return (
    <div className="dashboard">
      <Navbar user={user} onLogout={onLogout} />
      <LeftSidebar />
      
      <div className="dashboard-content-with-sidebar">
        <div className="container">
          <div className="page-header">
            <h1>🚚 Supplier Management</h1>
            <button 
              className="btn btn-primary"
              onClick={() => {
                resetForm();
                setShowCreateForm(true);
              }}
            >
              {showCreateForm ? 'Cancel' : '+ Create New Supplier'}
            </button>
          </div>

          {error && (
            <div className={`error-message ${error.includes('successfully') ? 'success' : ''}`}>
              {error}
            </div>
          )}

          {showCreateForm && (
            <div className="card create-form">
              <h2>{editingId ? 'Edit Supplier' : 'Create New Supplier'}</h2>
              <form onSubmit={handleSubmit}>
                <div className="form-row">
                  <div className="form-group">
                    <label>Supplier Code <span className="required">*</span></label>
                    <input
                      type="text"
                      name="supplierCode"
                      value={formData.supplierCode}
                      onChange={handleInputChange}
                      placeholder="e.g., SUP001"
                      required
                    />
                  </div>
                  <div className="form-group">
                    <label>Supplier Name <span className="required">*</span></label>
                    <input
                      type="text"
                      name="supplierName"
                      value={formData.supplierName}
                      onChange={handleInputChange}
                      placeholder="e.g., ABC Food Supplier"
                      required
                    />
                  </div>
                </div>

                <div className="form-actions">
                  <button type="submit" className="btn btn-success">
                    {editingId ? 'Update Supplier' : 'Create Supplier'}
                  </button>
                  <button type="button" className="btn btn-secondary" onClick={resetForm}>
                    Cancel
                  </button>
                </div>
              </form>
            </div>
          )}

          {loading ? (
            <div className="loading">Loading suppliers...</div>
          ) : (
            <div className="table-responsive">
              <table className="table">
                <thead>
                  <tr>
                    <th>Supplier ID</th>
                    <th>Supplier Code</th>
                    <th>Supplier Name</th>
                    <th>Created Date</th>
                    <th>Actions</th>
                  </tr>
                </thead>
                <tbody>
                  {suppliers.length === 0 ? (
                    <tr>
                      <td colSpan="5" style={{textAlign: 'center', padding: '40px'}}>
                        No suppliers found. Create your first supplier!
                      </td>
                    </tr>
                  ) : (
                    suppliers.map((supplier) => (
                      <tr key={supplier.supplierId}>
                        <td>{supplier.supplierId}</td>
                        <td>{supplier.supplierCode}</td>
                        <td>{supplier.supplierName}</td>
                        <td>{new Date(supplier.createdDate).toLocaleString()}</td>
                        <td className="action-buttons">
                          <button
                            className="btn btn-sm btn-edit"
                            onClick={() => handleEdit(supplier)}
                          >
                            Edit
                          </button>
                          <button
                            className="btn btn-sm btn-delete"
                            onClick={() => handleDelete(supplier.supplierId)}
                          >
                            Delete
                          </button>
                        </td>
                      </tr>
                    ))
                  )}
                </tbody>
              </table>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

export default Suppliers;
