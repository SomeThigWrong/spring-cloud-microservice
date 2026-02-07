import React, { useState, useEffect } from 'react';
import Navbar from './Navbar';
import { orderAPI } from '../services/api';
import './Orders.css';

function Orders({ user, onLogout }) {
  const [orders, setOrders] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [showCreateForm, setShowCreateForm] = useState(false);
  const [formData, setFormData] = useState({
    plantId: 1,
    supplierId: 1,
    plantName: '',
    supplierName: '',
    orderType: 'REGULAR',
    orderStatus: 'PENDING'
  });

  useEffect(() => {
    fetchOrders();
  }, []);

  const fetchOrders = async () => {
    try {
      setLoading(true);
      const response = await orderAPI.getAllOrders();
      setOrders(response.data);
      setError('');
    } catch (err) {
      setError('Failed to load orders. Make sure the order service is running.');
      console.error('Error fetching orders:', err);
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
      const orderData = {
        ...formData,
        orderDate: new Date().toISOString()
      };
      await orderAPI.createOrder(orderData);
      setShowCreateForm(false);
      setFormData({
        plantId: 1,
        supplierId: 1,
        plantName: '',
        supplierName: '',
        orderType: 'REGULAR',
        orderStatus: 'PENDING'
      });
      fetchOrders();
    } catch (err) {
      setError('Failed to create order: ' + (err.response?.data?.message || err.message));
    }
  };

  const handleStatusUpdate = async (orderId, newStatus) => {
    try {
      await orderAPI.updateOrderStatus(orderId, newStatus);
      fetchOrders();
    } catch (err) {
      setError('Failed to update order status');
    }
  };

  const handleDeleteOrder = async (orderId) => {
    if (window.confirm('Are you sure you want to delete this order?')) {
      try {
        await orderAPI.deleteOrder(orderId);
        fetchOrders();
      } catch (err) {
        setError('Failed to delete order');
      }
    }
  };

  const getStatusBadgeClass = (status) => {
    const statusMap = {
      'PENDING': 'badge-pending',
      'CONFIRMED': 'badge-confirmed',
      'IN_PROGRESS': 'badge-in-progress',
      'COMPLETED': 'badge-completed',
      'CANCELLED': 'badge-cancelled'
    };
    return `badge ${statusMap[status] || 'badge-pending'}`;
  };

  return (
    <div className="orders-page">
      <Navbar user={user} onLogout={onLogout} />
      
      <div className="orders-content">
        <div className="container">
          <div className="page-header">
            <h1>📦 Order Management</h1>
            <button 
              className="btn btn-primary"
              onClick={() => setShowCreateForm(!showCreateForm)}
            >
              {showCreateForm ? 'Cancel' : '+ Create New Order'}
            </button>
          </div>

          {error && <div className="error-message">{error}</div>}

          {showCreateForm && (
            <div className="card create-form">
              <h2>Create New Order</h2>
              <form onSubmit={handleSubmit}>
                <div className="form-row">
                  <div className="form-group">
                    <label>Plant ID</label>
                    <input
                      type="number"
                      name="plantId"
                      value={formData.plantId}
                      onChange={handleInputChange}
                      required
                    />
                  </div>
                  <div className="form-group">
                    <label>Plant Name</label>
                    <input
                      type="text"
                      name="plantName"
                      value={formData.plantName}
                      onChange={handleInputChange}
                      placeholder="e.g., Main Restaurant"
                      required
                    />
                  </div>
                </div>

                <div className="form-row">
                  <div className="form-group">
                    <label>Supplier ID</label>
                    <input
                      type="number"
                      name="supplierId"
                      value={formData.supplierId}
                      onChange={handleInputChange}
                      required
                    />
                  </div>
                  <div className="form-group">
                    <label>Supplier Name</label>
                    <input
                      type="text"
                      name="supplierName"
                      value={formData.supplierName}
                      onChange={handleInputChange}
                      placeholder="e.g., ABC Supplier"
                      required
                    />
                  </div>
                </div>

                <div className="form-row">
                  <div className="form-group">
                    <label>Order Type</label>
                    <select
                      name="orderType"
                      value={formData.orderType}
                      onChange={handleInputChange}
                    >
                      <option value="REGULAR">Regular</option>
                      <option value="URGENT">Urgent</option>
                      <option value="BULK">Bulk</option>
                    </select>
                  </div>
                  <div className="form-group">
                    <label>Status</label>
                    <select
                      name="orderStatus"
                      value={formData.orderStatus}
                      onChange={handleInputChange}
                    >
                      <option value="PENDING">Pending</option>
                      <option value="CONFIRMED">Confirmed</option>
                      <option value="IN_PROGRESS">In Progress</option>
                      <option value="COMPLETED">Completed</option>
                      <option value="CANCELLED">Cancelled</option>
                    </select>
                  </div>
                </div>

                <div className="form-actions">
                  <button type="submit" className="btn btn-success">
                    Create Order
                  </button>
                  <button 
                    type="button" 
                    className="btn btn-secondary"
                    onClick={() => setShowCreateForm(false)}
                  >
                    Cancel
                  </button>
                </div>
              </form>
            </div>
          )}

          <div className="card">
            <h2>All Orders</h2>
            {loading ? (
              <div className="loading">Loading orders...</div>
            ) : orders.length === 0 ? (
              <div className="empty-state">
                <p>📦 No orders found. Create your first order!</p>
              </div>
            ) : (
              <div className="table-responsive">
                <table className="table">
                  <thead>
                    <tr>
                      <th>ID</th>
                      <th>Plant</th>
                      <th>Supplier</th>
                      <th>Type</th>
                      <th>Status</th>
                      <th>Order Date</th>
                      <th>Actions</th>
                    </tr>
                  </thead>
                  <tbody>
                    {orders.map((order) => (
                      <tr key={order.id}>
                        <td>#{order.id}</td>
                        <td>
                          <strong>{order.plantName}</strong>
                          <br />
                          <small>ID: {order.plantId}</small>
                        </td>
                        <td>
                          <strong>{order.supplierName}</strong>
                          <br />
                          <small>ID: {order.supplierId}</small>
                        </td>
                        <td>
                          <span className="badge badge-pending">{order.orderType}</span>
                        </td>
                        <td>
                          <span className={getStatusBadgeClass(order.orderStatus)}>
                            {order.orderStatus}
                          </span>
                        </td>
                        <td>{new Date(order.orderDate).toLocaleDateString()}</td>
                        <td className="action-buttons">
                          {order.orderStatus === 'PENDING' && (
                            <button
                              className="btn btn-sm btn-success"
                              onClick={() => handleStatusUpdate(order.id, 'CONFIRMED')}
                            >
                              Confirm
                            </button>
                          )}
                          {order.orderStatus === 'CONFIRMED' && (
                            <button
                              className="btn btn-sm btn-primary"
                              onClick={() => handleStatusUpdate(order.id, 'IN_PROGRESS')}
                            >
                              Start
                            </button>
                          )}
                          {order.orderStatus === 'IN_PROGRESS' && (
                            <button
                              className="btn btn-sm btn-success"
                              onClick={() => handleStatusUpdate(order.id, 'COMPLETED')}
                            >
                              Complete
                            </button>
                          )}
                          <button
                            className="btn btn-sm btn-danger"
                            onClick={() => handleDeleteOrder(order.id)}
                          >
                            Delete
                          </button>
                        </td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}

export default Orders;

