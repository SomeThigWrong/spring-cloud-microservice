import React, { useState } from 'react';
import { Link, useLocation } from 'react-router-dom';
import './LeftSidebar.css';

function LeftSidebar() {
  const location = useLocation();
  const [showCategoryDropdown, setShowCategoryDropdown] = useState(false);

  const navigationItems = [
    {
      title: 'Dashboard',
      icon: '🏠',
      link: '/dashboard',
      color: '#667eea'
    },
    {
      title: 'Orders',
      icon: '📦',
      link: '/orders',
      color: '#667eea'
    },
    {
      title: 'Deliveries',
      icon: '🚚',
      link: '/deliveries',
      color: '#28a745'
    },
    {
      title: 'Returns',
      icon: '↩️',
      link: '/returns',
      color: '#ffc107'
    },
    {
      title: 'Complaints',
      icon: '⚠️',
      link: '/complaints',
      color: '#dc3545'
    }
  ];

  const categoryModules = [
    {
      title: 'Restaurant Management',
      icon: '🏢',
      link: '/restaurants',
      color: '#17a2b8'
    },
    {
      title: 'Supplier Management',
      icon: '🚚',
      link: '/suppliers',
      color: '#fd7e14'
    },
    {
      title: 'Product Management',
      icon: '📦',
      link: '/products',
      color: '#6f42c1'
    }
  ];

  return (
    <div className="left-sidebar">
      <div className="sidebar-section">
        <h3 className="sidebar-header">📋 Navigation</h3>
        <div className="sidebar-modules">
          {navigationItems.map((item, index) => (
            <Link 
              to={item.link} 
              key={index} 
              className={`sidebar-module-item ${location.pathname === item.link ? 'active' : ''}`}
              style={{ borderLeftColor: item.color }}
            >
              <div className="sidebar-module-icon">{item.icon}</div>
              <div className="sidebar-module-text">
                <h4>{item.title}</h4>
              </div>
              <div className="sidebar-module-arrow" style={{ color: item.color }}>
                →
              </div>
            </Link>
          ))}
        </div>
      </div>

      <div className="sidebar-section">
        <div 
          className={`category-management-dropdown ${showCategoryDropdown ? 'expanded' : ''}`}
          onClick={() => setShowCategoryDropdown(!showCategoryDropdown)}
        >
          <div className="category-dropdown-header">
            <div className="sidebar-module-icon">📂</div>
            <div className="sidebar-module-text">
              <h4>Category Management</h4>
            </div>
            <div className="dropdown-arrow">
              {showCategoryDropdown ? '▼' : '▶'}
            </div>
          </div>
        </div>

        {showCategoryDropdown && (
          <div className="category-dropdown-menu">
            {categoryModules.map((module, index) => (
              <Link 
                to={module.link} 
                key={index} 
                className={`category-menu-item ${location.pathname === module.link ? 'active' : ''}`}
                style={{ borderLeftColor: module.color }}
                onClick={() => setShowCategoryDropdown(false)}
              >
                <div className="sidebar-module-icon">{module.icon}</div>
                <div className="sidebar-module-text">
                  <h4>{module.title}</h4>
                </div>
                <div className="sidebar-module-arrow" style={{ color: module.color }}>
                  →
                </div>
              </Link>
            ))}
          </div>
        )}
      </div>
    </div>
  );
}

export default LeftSidebar;

