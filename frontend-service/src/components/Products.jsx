import React, { useState, useEffect } from 'react';
import Navbar from './Navbar';
import LeftSidebar from './LeftSidebar';
import { productAPI } from '../services/api';
import './Orders.css';

function Products({ user, onLogout }) {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [showCreateForm, setShowCreateForm] = useState(false);
  const [editingId, setEditingId] = useState(null);
  const [formData, setFormData] = useState({
    productCode: '',
    productName: ''
  });

  useEffect(() => {
    fetchProducts();
  }, []);

  const fetchProducts = async () => {
    try {
      setLoading(true);
      const response = await productAPI.getAllProducts();
      setProducts(response.data);
      setError('');
    } catch (err) {
      setError('Failed to load products. Make sure the service is running.');
      console.error('Error fetching products:', err);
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
        await productAPI.updateProduct(editingId, formData);
        setError('Product updated successfully!');
      } else {
        await productAPI.createProduct(formData);
        setError('Product created successfully!');
      }
      resetForm();
      fetchProducts();
    } catch (err) {
      setError('Failed to save product: ' + (err.response?.data?.message || err.message));
    }
  };

  const handleEdit = (product) => {
    setEditingId(product.productId);
    setFormData({
      productCode: product.productCode,
      productName: product.productName
    });
    setShowCreateForm(true);
  };

  const handleDelete = async (productId) => {
    if (window.confirm('Are you sure you want to delete this product?')) {
      try {
        await productAPI.deleteProduct(productId);
        fetchProducts();
        setError('Product deleted successfully!');
      } catch (err) {
        setError('Failed to delete product');
      }
    }
  };

  const resetForm = () => {
    setShowCreateForm(false);
    setEditingId(null);
    setFormData({
      productCode: '',
      productName: ''
    });
  };

  return (
    <div className="dashboard">
      <Navbar user={user} onLogout={onLogout} />
      <LeftSidebar />
      
      <div className="dashboard-content-with-sidebar">
        <div className="container">
          <div className="page-header">
            <h1>📦 Product Management</h1>
            <button 
              className="btn btn-primary"
              onClick={() => {
                resetForm();
                setShowCreateForm(true);
              }}
            >
              {showCreateForm ? 'Cancel' : '+ Create New Product'}
            </button>
          </div>

          {error && (
            <div className={`error-message ${error.includes('successfully') ? 'success' : ''}`}>
              {error}
            </div>
          )}

          {showCreateForm && (
            <div className="card create-form">
              <h2>{editingId ? 'Edit Product' : 'Create New Product'}</h2>
              <form onSubmit={handleSubmit}>
                <div className="form-row">
                  <div className="form-group">
                    <label>Product Code <span className="required">*</span></label>
                    <input
                      type="text"
                      name="productCode"
                      value={formData.productCode}
                      onChange={handleInputChange}
                      placeholder="e.g., PRD001"
                      required
                    />
                  </div>
                  <div className="form-group">
                    <label>Product Name <span className="required">*</span></label>
                    <input
                      type="text"
                      name="productName"
                      value={formData.productName}
                      onChange={handleInputChange}
                      placeholder="e.g., Fresh Tomatoes"
                      required
                    />
                  </div>
                </div>

                <div className="form-actions">
                  <button type="submit" className="btn btn-success">
                    {editingId ? 'Update Product' : 'Create Product'}
                  </button>
                  <button type="button" className="btn btn-secondary" onClick={resetForm}>
                    Cancel
                  </button>
                </div>
              </form>
            </div>
          )}

          {loading ? (
            <div className="loading">Loading products...</div>
          ) : (
            <div className="table-responsive">
              <table className="table">
                <thead>
                  <tr>
                    <th>Product ID</th>
                    <th>Product Code</th>
                    <th>Product Name</th>
                    <th>Created Date</th>
                    <th>Actions</th>
                  </tr>
                </thead>
                <tbody>
                  {products.length === 0 ? (
                    <tr>
                      <td colSpan="5" style={{textAlign: 'center', padding: '40px'}}>
                        No products found. Create your first product!
                      </td>
                    </tr>
                  ) : (
                    products.map((product) => (
                      <tr key={product.productId}>
                        <td>{product.productId}</td>
                        <td>{product.productCode}</td>
                        <td>{product.productName}</td>
                        <td>{new Date(product.createdDate).toLocaleString()}</td>
                        <td className="action-buttons">
                          <button
                            className="btn btn-sm btn-edit"
                            onClick={() => handleEdit(product)}
                          >
                            Edit
                          </button>
                          <button
                            className="btn btn-sm btn-delete"
                            onClick={() => handleDelete(product.productId)}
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

export default Products;
