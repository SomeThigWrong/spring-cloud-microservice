import React from 'react';
import { Link } from 'react-router-dom';
import './Navbar.css';

function Navbar({ user, onLogout }) {
  return (
    <nav className="navbar">
      <div className="container">
        <div className="navbar-content">
          <div className="navbar-brand">
            <Link to="/dashboard">
              🏢 <span>Microservices</span>
            </Link>
          </div>

          <div className="navbar-user">
            <div className="user-info">
              <span className="user-name">{user?.username}</span>
              <span className="user-role">{user?.role}</span>
            </div>
            <button onClick={onLogout} className="btn-logout">
              Logout 🚪
            </button>
          </div>
        </div>
      </div>
    </nav>
  );
}

export default Navbar;

