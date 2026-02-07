# Frontend Service - React Application

Modern React-based frontend for the Microservices Management System.

## 🚀 Technology Stack

- **React 18** - UI library
- **React Router v6** - Client-side routing
- **Axios** - HTTP client
- **Vite** - Build tool and dev server
- **Nginx** - Production web server

## 📋 Features

- ✅ User Authentication (Login/Register)
- ✅ Dashboard with system overview
- ✅ Order Management (Create, View, Update, Delete)
- ✅ Responsive design
- ✅ Modern UI with gradient themes
- ✅ Protected routes
- ✅ Token-based authentication
- ✅ Integration with API Gateway

## 🛠️ Development

### Prerequisites

- Node.js 18+
- npm or yarn

### Installation

```bash
# Install dependencies
npm install

# Start development server
npm run dev

# Build for production
npm run build

# Preview production build
npm run preview
```

### Development Server

The development server runs on `http://localhost:3000` and includes:
- Hot Module Replacement (HMR)
- Proxy configuration for API Gateway
- Fast refresh for React components

## 🐳 Docker

### Build Docker Image

```bash
docker build -t frontend-service:latest .
```

### Run Container

```bash
docker run -p 80:80 frontend-service:latest
```

The Dockerfile uses a multi-stage build:
1. **Stage 1**: Build React application with Node.js
2. **Stage 2**: Serve static files with Nginx

## 📁 Project Structure

```
frontend-service/
├── src/
│   ├── components/        # React components
│   │   ├── Login.jsx
│   │   ├── Register.jsx
│   │   ├── Dashboard.jsx
│   │   ├── Orders.jsx
│   │   ├── Navbar.jsx
│   │   └── *.css
│   ├── services/
│   │   └── api.js         # API service layer
│   ├── App.jsx            # Main App component
│   ├── main.jsx           # Entry point
│   └── *.css              # Global styles
├── index.html             # HTML template
├── vite.config.js         # Vite configuration
├── package.json           # Dependencies
├── Dockerfile             # Multi-stage Docker build
└── nginx.conf             # Nginx configuration
```

## 🔌 API Integration

The frontend communicates with backend services through the API Gateway:

- **Base URL**: `http://api-gateway-service:8080` (in production)
- **Local Dev**: `http://localhost:8080`

### Available APIs

- **Auth Service**: `/auth/*`
- **Order Service**: `/orders/*`
- **Delivery Service**: `/deliveries/*`
- **Return Goods**: `/return-goods/*`
- **Complaint Service**: `/complaints/*`

## 🎨 UI/UX Features

- Modern gradient color scheme
- Responsive design (mobile-friendly)
- Loading states and error handling
- Toast notifications
- Status badges and indicators
- Interactive forms with validation

## 🚀 Deployment

### Kubernetes

The service is deployed via Kubernetes with the following configuration:

```yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: frontend-service
spec:
  replicas: 2
  template:
    spec:
      containers:
      - name: frontend
        image: frontend-service:latest
        ports:
        - containerPort: 80
```

### Environment Variables

The application adapts based on the environment:
- Automatically detects localhost vs production
- Configures API base URL accordingly

## 📝 Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run preview` - Preview production build locally

## 🔐 Authentication

The application uses token-based authentication:
- Tokens stored in localStorage
- Automatic token injection in API requests
- Protected routes with redirect to login

### Demo Credentials

- **Restaurant**: `restaurant` / `password123`
- **Supplier**: `supplier` / `password123`
- **Admin**: `admin` / `admin123`

## 🎯 Pages

1. **Login** (`/login`) - User authentication
2. **Register** (`/register`) - New user registration
3. **Dashboard** (`/dashboard`) - System overview
4. **Orders** (`/orders`) - Order management

## 📊 Performance

- Optimized production build with Vite
- Code splitting and lazy loading
- Gzip compression via Nginx
- Static asset caching
- Minified CSS and JavaScript

## 🛡️ Security

- XSS protection headers
- CORS configured
- Secure token storage
- Input validation
- Protected routes

## 📞 Support

For issues or questions, refer to the main project documentation or contact the development team.
