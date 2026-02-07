import React from 'react';
import Navbar from './Navbar';
import LeftSidebar from './LeftSidebar';
import './Dashboard.css';

function Dashboard({ user, onLogout }) {
  return (
    <div className="dashboard">
      <Navbar user={user} onLogout={onLogout} />
      <LeftSidebar />
      
      <div className="dashboard-content-with-sidebar">
        <div className="container">
          <div className="welcome-section">
            <h1>Welcome back, {user?.username}! 👋</h1>
            <p>Role: <span className="role-badge">{user?.role}</span></p>
          </div>

          <div className="dashboard-main">
            {/* Statistics Section */}
            <div className="statistics-section">
              <h2>📊 Statistics</h2>
              <div className="stats-grid-horizontal">
                <div className="stat-card" style={{ borderLeftColor: '#667eea' }}>
                  <div className="stat-icon">📦</div>
                  <div className="stat-info">
                    <h3>Total Orders</h3>
                    <p className="stat-value">-</p>
                  </div>
                </div>
                <div className="stat-card" style={{ borderLeftColor: '#28a745' }}>
                  <div className="stat-icon">✅</div>
                  <div className="stat-info">
                    <h3>Completed</h3>
                    <p className="stat-value">-</p>
                  </div>
                </div>
                <div className="stat-card" style={{ borderLeftColor: '#ffc107' }}>
                  <div className="stat-icon">⏳</div>
                  <div className="stat-info">
                    <h3>Pending</h3>
                    <p className="stat-value">-</p>
                  </div>
                </div>
                <div className="stat-card" style={{ borderLeftColor: '#dc3545' }}>
                  <div className="stat-icon">⚠️</div>
                  <div className="stat-info">
                    <h3>Issues</h3>
                    <p className="stat-value">-</p>
                  </div>
                </div>
              </div>
            </div>

            <div className="info-section">
              <div className="info-card">
                <h3>🎯 System Information</h3>
                <ul>
                  <li><strong>API Gateway:</strong> Port 8080</li>
                  <li><strong>Service Discovery:</strong> Eureka Server (8761)</li>
                  <li><strong>Monitoring:</strong> Prometheus (9090) & Grafana (3000)</li>
                  <li><strong>Tracing:</strong> Zipkin (9411)</li>
                </ul>
              </div>
              <div className="info-card">
                <h3>📊 Business Flow</h3>
                <ol>
                  <li>Restaurants create orders selecting suppliers and items</li>
                  <li>Suppliers audit and confirm orders</li>
                  <li>System generates deliveries upon confirmation</li>
                  <li>Restaurants can create returns for quality issues</li>
                  <li>Complaints are audited by QA and Supply Chain teams</li>
                </ol>
              </div>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Dashboard;

