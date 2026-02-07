import React, { useState, useEffect } from 'react';
import Navbar from './Navbar';
import LeftSidebar from './LeftSidebar';
import { restaurantAPI } from '../services/api';
import './Orders.css';

function Restaurants({ user, onLogout }) {
  const [restaurants, setRestaurants] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [showCreateForm, setShowCreateForm] = useState(false);
  const [editingId, setEditingId] = useState(null);
  const [formData, setFormData] = useState({
    plantCode: '',
    plantName: ''
  });

  useEffect(() => {
    fetchRestaurants();
  }, []);

  const fetchRestaurants = async () => {
    try {
      setLoading(true);
      const response = await restaurantAPI.getAllRestaurants();
      setRestaurants(response.data);
      setError('');
    } catch (err) {
      setError('Failed to load restaurants. Make sure the service is running.');
      console.error('Error fetching restaurants:', err);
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
        await restaurantAPI.updateRestaurant(editingId, formData);
        setError('Restaurant updated successfully!');
      } else {
        await restaurantAPI.createRestaurant(formData);
        setError('Restaurant created successfully!');
      }
      resetForm();
      fetchRestaurants();
    } catch (err) {
      setError('Failed to save restaurant: ' + (err.response?.data?.message || err.message));
    }
  };

  const handleEdit = (restaurant) => {
    setEditingId(restaurant.plantId);
    setFormData({
      plantCode: restaurant.plantCode,
      plantName: restaurant.plantName
    });
    setShowCreateForm(true);
  };

  const handleDelete = async (plantId) => {
    if (window.confirm('Are you sure you want to delete this restaurant?')) {
      try {
        await restaurantAPI.deleteRestaurant(plantId);
        fetchRestaurants();
        setError('Restaurant deleted successfully!');
      } catch (err) {
        setError('Failed to delete restaurant');
      }
    }
  };

  const resetForm = () => {
    setShowCreateForm(false);
    setEditingId(null);
    setFormData({
      plantCode: '',
      plantName: ''
    });
  };

  return (
    <div className="dashboard">
      <Navbar user={user} onLogout={onLogout} />
      <LeftSidebar />
      
      <div className="dashboard-content-with-sidebar">
        <div className="container">
          <div className="page-header">
            <h1>🏢 Restaurant Management</h1>
            <button 
              className="btn btn-primary"
              onClick={() => {
                resetForm();
                setShowCreateForm(true);
              }}
            >
              {showCreateForm ? 'Cancel' : '+ Create New Restaurant'}
            </button>
          </div>

          {error && (
            <div className={`error-message ${error.includes('successfully') ? 'success' : ''}`}>
              {error}
            </div>
          )}

          {showCreateForm && (
            <div className="card create-form">
              <h2>{editingId ? 'Edit Restaurant' : 'Create New Restaurant'}</h2>
              <form onSubmit={handleSubmit}>
                <div className="form-row">
                  <div className="form-group">
                    <label>Plant Code <span className="required">*</span></label>
                    <input
                      type="text"
                      name="plantCode"
                      value={formData.plantCode}
                      onChange={handleInputChange}
                      placeholder="e.g., PLT001"
                      required
                    />
                  </div>
                  <div className="form-group">
                    <label>Plant Name <span className="required">*</span></label>
                    <input
                      type="text"
                      name="plantName"
                      value={formData.plantName}
                      onChange={handleInputChange}
                      placeholder="e.g., Downtown Restaurant"
                      required
                    />
                  </div>
                </div>

                <div className="form-actions">
                  <button type="submit" className="btn btn-success">
                    {editingId ? 'Update Restaurant' : 'Create Restaurant'}
                  </button>
                  <button type="button" className="btn btn-secondary" onClick={resetForm}>
                    Cancel
                  </button>
                </div>
              </form>
            </div>
          )}

          {loading ? (
            <div className="loading">Loading restaurants...</div>
          ) : (
            <div className="table-responsive">
              <table className="table">
                <thead>
                  <tr>
                    <th>Plant ID</th>
                    <th>Plant Code</th>
                    <th>Plant Name</th>
                    <th>Created Date</th>
                    <th>Actions</th>
                  </tr>
                </thead>
                <tbody>
                  {restaurants.length === 0 ? (
                    <tr>
                      <td colSpan="5" style={{textAlign: 'center', padding: '40px'}}>
                        No restaurants found. Create your first restaurant!
                      </td>
                    </tr>
                  ) : (
                    restaurants.map((restaurant) => (
                      <tr key={restaurant.plantId}>
                        <td>{restaurant.plantId}</td>
                        <td>{restaurant.plantCode}</td>
                        <td>{restaurant.plantName}</td>
                        <td>{new Date(restaurant.createdDate).toLocaleString()}</td>
                        <td className="action-buttons">
                          <button
                            className="btn btn-sm btn-edit"
                            onClick={() => handleEdit(restaurant)}
                          >
                            Edit
                          </button>
                          <button
                            className="btn btn-sm btn-delete"
                            onClick={() => handleDelete(restaurant.plantId)}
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

export default Restaurants;
