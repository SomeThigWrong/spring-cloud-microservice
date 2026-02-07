# Spring Cloud Microservices Architecture

This project implements a comprehensive microservices architecture using Spring Cloud with the following features:

## Architecture Overview

### Core Microservices
1. **Eureka Server** - Service Discovery
2. **Config Server** - Centralized Configuration
3. **API Gateway** - Load Balancer and Router
4. **Auth Service** - OAuth2 Authentication & Authorization
5. **Order Service** - Order Management
6. **Delivery Service** - Delivery Management
7. **Return Goods Service** - Return Goods Management
8. **Complaint Service** - Complaint Management
9. **PostgreSQL Service** - Database Management & Monitoring

### Supporting Services
10. **Kafka Service** - Message Broker
11. **Email Service** - Email Notifications
12. **File Service** - File Upload/Download
13. **Redis Service** - Caching
14. **Frontend Service** - Web UI
15. **Zipkin Server** - Distributed Tracing

### Monitoring & Observability
- **Prometheus** - Metrics Collection
- **Grafana** - Metrics Visualization
- **ELK Stack** - Centralized Logging
- **Zipkin** - Distributed Tracing

## Database Schema

### Order Service
- **Order**: Id, PlantId, SupplierId, PlantName, SupplierName, OrderStatus, OrderType, OrderDate, CreatedDate
- **OrderDetail**: OrderId, MaterialId, MaterialName, OrderQuantity, DeliveryQuantity, ReceivingQuantity, OrderUnit

### Delivery Service
- **Delivery**: Id, PlantId, SupplierId, PlantName, SupplierName, OrderType, DeliveryStatus, DeliveryDate, CreatedDate
- **DeliveryDetail**: DeliveryId, MaterialId, MaterialName, OrderQuantity, DeliveryQuantity, ReceivingQuantity, OrderUnit

### Return Goods Service
- **ReturnGoods**: Id, PlantId, SupplierId, PlantName, SupplierName, ReturnDate, ReturnStatus, CreatedDate
- **ReturnGoodsDetail**: ReturnGoodsId, MaterialId, MaterialName, ReturnQuantity, DeliveryQuantity, ReceivingQuantity, OrderUnit

### Complaint Service
- **Complaint**: Id, DeliveryId, PlantId, SupplierId, PlantName, SupplierName, ComplaintStatus, ComplaintDate, CreatedDate
- **ComplaintDetail**: ComplaintId, MaterialId, MaterialName, ComplaintQuantity, ComplaintStatusItem, OrderQuantity, DeliveryQuantity, ReceivingQuantity, ErrorType, ErrorReason, ActionType, Action

## Business Flow

### Order Flow
1. Restaurants (Plants) create orders by selecting supplier, orderDate, expectedDelivery and order items
2. Suppliers audit orders and confirm capability to deliver
3. If confirmed, system generates delivery for the order

### Delivery Flow
1. After supplier confirms order, system generates delivery
2. Supplier delivers items to restaurant
3. Supplier confirms delivery in system
4. Order and delivery marked as complete

### Return Goods Flow
1. Restaurants create ReturnGoods form for quality issues
2. Restaurants select supplier and items to return
3. Supplier confirms ReturnGoods
4. Flow completes

### Complaint Flow
1. Restaurants choose specific delivery and items for complaint
2. Quality Assurance and Supplier Chain audit complaints
3. Complaints are processed and resolved

## Technology Stack

- **Spring Boot 3.2.0**
- **Spring Cloud 2023.0.0**
- **Spring Cloud Gateway** - API Gateway
- **Spring Cloud Netflix Eureka** - Service Discovery
- **Spring Cloud Config** - Configuration Management
- **Spring Security OAuth2** - Authentication
- **Spring Data JPA** - Data Access
- **Spring Kafka** - Message Broker
- **MySQL** - Database
- **Redis** - Caching
- **Kubernetes** - Container Orchestration
- **Docker** - Containerization
- **Prometheus** - Metrics
- **Grafana** - Visualization
- **ELK Stack** - Logging
- **Zipkin** - Tracing

## Prerequisites

- Java 17+
- Maven 3.6+
- Docker
- Kubernetes cluster
- MySQL 8.0+
- Redis
- Kafka

## Quick Start

### 1. Build the Project
```bash
mvn clean install
```

### 2. Build Docker Images
```bash
# Build all services
docker build -t eureka-server:latest ./eureka-server
docker build -t config-server:latest ./config-server
docker build -t api-gateway:latest ./api-gateway
docker build -t auth-service:latest ./auth-service
docker build -t order-service:latest ./order-service
docker build -t delivery-service:latest ./delivery-service
docker build -t return-goods-service:latest ./return-goods-service
docker build -t complaint-service:latest ./complaint-service
```

### 3. Deploy to Kubernetes

**NEW: Improved deployments with proper startup ordering!** ✨

```bash
# One command deployment (recommended)
./deploy-k8s-improved.sh

# Or manual deployment
kubectl apply -f k8s/mysql-deployment-improved.yaml
kubectl wait --for=condition=available deployment/mysql --timeout=180s

kubectl apply -f k8s/eureka-server-deployment-improved.yaml
kubectl wait --for=condition=available deployment/eureka-server --timeout=240s

kubectl apply -f k8s/auth-service-deployment-improved.yaml
kubectl apply -f k8s/order-service-deployment-improved.yaml
kubectl apply -f k8s/api-gateway-deployment-improved.yaml
kubectl apply -f k8s/frontend-service-deployment-improved.yaml
```

See **[K8S-STARTUP-GUIDE.md](docs/K8S-STARTUP-GUIDE.md)** for details and **[K8S-QUICK-DEPLOY.md](docs/K8S-QUICK-DEPLOY.md)** for quick reference.

### 4. Access Services
- **API Gateway**: http://localhost:8080
- **Eureka Dashboard**: http://localhost:8761
- **Prometheus**: http://localhost:9090
- **Grafana**: http://localhost:3000 (admin/admin)
- **Zipkin**: http://localhost:9411
- **Kibana**: http://localhost:5601

## Features

### Saga Pattern Implementation
- Distributed transaction management
- Compensation patterns for rollback
- Event-driven architecture with Kafka

### Auto-scaling & Load Balancing
- Kubernetes HPA (Horizontal Pod Autoscaler)
- Load balancing with API Gateway
- Service discovery with Eureka

### Monitoring & Observability
- **Spring Cloud Sleuth** for distributed tracing
- **Zipkin** for trace visualization
- **Prometheus** for metrics collection
- **Grafana** for metrics visualization
- **ELK Stack** for centralized logging

### Security
- OAuth2 authentication
- JWT tokens
- Role-based access control
- API Gateway security

### Caching
- Redis for distributed caching
- Cache-aside pattern implementation

## API Endpoints

### Order Service
- `POST /orders` - Create order
- `GET /orders/{id}` - Get order by ID
- `GET /orders` - Get all orders
- `GET /orders/plant/{plantId}` - Get orders by plant
- `GET /orders/supplier/{supplierId}` - Get orders by supplier
- `PUT /orders/{id}/status` - Update order status
- `DELETE /orders/{id}` - Delete order

### Delivery Service
- `POST /deliveries` - Create delivery
- `GET /deliveries/{id}` - Get delivery by ID
- `GET /deliveries` - Get all deliveries
- `PUT /deliveries/{id}/status` - Update delivery status

### Auth Service
- `POST /auth/login` - User login
- `POST /auth/register` - User registration
- `POST /auth/refresh` - Refresh token
- `POST /auth/logout` - User logout

### PostgreSQL Service
- `POST /postgresql/databases` - Create database
- `GET /postgresql/databases/{id}` - Get database by ID
- `GET /postgresql/databases` - Get all databases
- `GET /postgresql/databases/active` - Get active databases
- `PUT /postgresql/databases/{id}/status` - Update database status
- `POST /postgresql/connection-pools` - Create connection pool
- `GET /postgresql/connection-pools/{id}` - Get connection pool by ID
- `GET /postgresql/connection-pools` - Get all connection pools
- `GET /postgresql/connection-pools/database/{databaseId}` - Get pools by database
- `POST /postgresql/test-connection` - Test database connection
- `GET /postgresql/health` - Health check

## Development

### Quick Start (5 Minutes)

See **[QUICK-START.md](docs/QUICK-START.md)** for the fastest way to get started!

```bash
# 1. Start infrastructure
docker-compose up -d

# 2. Build services
mvn clean install -DskipTests

# 3. Start core services (separate terminals)
cd eureka-server && mvn spring-boot:run
cd config-server && mvn spring-boot:run
cd api-gateway && mvn spring-boot:run
cd auth-service && mvn spring-boot:run
cd order-service && mvn spring-boot:run

# 4. Start React frontend
cd frontend-service/src/main/webapp
npm install && npm run dev

# 5. Open browser
open http://localhost:3000
```

### Running Locally
1. Start infrastructure services (MySQL, Redis, Kafka)
2. Start Eureka Server
3. Start Config Server
4. Start API Gateway
5. Start business services
6. Start React frontend

### Testing

See **[TESTING-GUIDE.md](docs/TESTING-GUIDE.md)** for comprehensive testing scenarios.

```bash
# Run tests
mvn test

# Integration tests
mvn verify

# API testing
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"password123"}'
```

## 🎨 Frontend (React)

A modern React-based frontend with:
- 🔐 Login & Registration
- 📦 Order Management (Create, View, Update, Delete)
- 🚚 Delivery Tracking
- ↩️ Returns Management
- ⚠️ Complaint Processing
- 📊 Dashboard with Stats

**Access**: http://localhost:3000 (development) or http://localhost:8090 (production)

See [frontend-service/README.md](frontend-service/README.md) for details.

## Production Considerations

### Security
- Use HTTPS in production
- Secure database connections
- Implement proper secret management
- Regular security updates

### Performance
- Database connection pooling
- Caching strategies
- Load testing
- Performance monitoring

### Reliability
- Circuit breakers
- Retry mechanisms
- Health checks
- Graceful shutdowns

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📚 Documentation

All detailed documentation has been organized in the **[docs/](docs/)** folder:

### 🚀 Getting Started
- **[START-HERE.md](docs/START-HERE.md)** - Complete setup guide
- **[QUICK-START.md](docs/QUICK-START.md)** - 5-minute quick start
- **[ARCHITECTURE.md](docs/ARCHITECTURE.md)** - System architecture

### ☸️ Kubernetes
- **[K8S-DEPLOYMENT-GUIDE.md](docs/K8S-DEPLOYMENT-GUIDE.md)** - Full deployment guide
- **[K8S-QUICK-DEPLOY.md](docs/K8S-QUICK-DEPLOY.md)** - Quick commands
- **[K8S-STARTUP-GUIDE.md](docs/K8S-STARTUP-GUIDE.md)** - Startup procedures

### 🔐 Authentication
- **[HOW-TO-LOGIN.md](docs/HOW-TO-LOGIN.md)** - Login guide
- **[LOGIN-TO-ORDERS-GUIDE.md](docs/LOGIN-TO-ORDERS-GUIDE.md)** - User flow

### 🧪 Testing
- **[TESTING-GUIDE.md](docs/TESTING-GUIDE.md)** - Testing scenarios
- **[PORT-FORWARD-GUIDE.md](docs/PORT-FORWARD-GUIDE.md)** - Port forwarding

### 📝 More Documentation
- **[Frontend Migration](docs/FRONTEND-MIGRATION-SUMMARY.md)** - React migration details
- **[What's New](docs/WHATS-NEW.md)** - Latest updates
- **[All Docs](docs/README.md)** - Complete documentation index

## License

This project is licensed under the MIT License.
