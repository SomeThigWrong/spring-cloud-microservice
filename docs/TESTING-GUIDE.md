# 🧪 Testing Guide - Spring Cloud Microservices

This comprehensive guide will help you test all components of the microservices architecture.

## Table of Contents
- [Prerequisites](#prerequisites)
- [Quick Start](#quick-start)
- [Starting the System](#starting-the-system)
- [Testing the Frontend](#testing-the-frontend)
- [Testing Individual Services](#testing-individual-services)
- [API Testing Examples](#api-testing-examples)
- [Troubleshooting](#troubleshooting)

---

## Prerequisites

Before testing, ensure you have:
- ✅ Java 17+ installed
- ✅ Maven 3.6+ installed
- ✅ Docker Desktop running
- ✅ Node.js 18+ and npm (for React frontend)
- ✅ kubectl configured (for Kubernetes testing)
- ✅ Postman or curl (for API testing)

---

## Quick Start

### 1. Start Infrastructure Services

```bash
# Navigate to project root
cd /Users/lebaocuong/spring-cloud-microservices

# Start Docker infrastructure using docker-compose
docker-compose up -d

# Verify services are running
docker ps

# You should see:
# - MySQL (port 3306)
# - PostgreSQL (port 5432)
# - Redis (port 6379)
# - Kafka & Zookeeper (ports 9092, 2181)
# - Elasticsearch, Kibana, Logstash (ELK)
# - Prometheus (port 9090)
# - Grafana (port 3000)
# - Zipkin (port 9411)
```

### 2. Build All Services

```bash
# Build all microservices
mvn clean install -DskipTests

# Or build individual services
cd eureka-server && mvn clean install && cd ..
cd config-server && mvn clean install && cd ..
cd api-gateway && mvn clean install && cd ..
cd auth-service && mvn clean install && cd ..
cd order-service && mvn clean install && cd ..
cd delivery-service && mvn clean install && cd ..
cd frontend-service && mvn clean install && cd ..
```

### 3. Start Services Locally (Development Mode)

Start services in this order:

```bash
# Terminal 1 - Eureka Server (Service Discovery)
cd eureka-server
mvn spring-boot:run
# Wait until: "Started EurekaServerApplication" (port 8761)

# Terminal 2 - Config Server
cd config-server
mvn spring-boot:run
# Wait until: "Started ConfigServerApplication" (port 8888)

# Terminal 3 - API Gateway
cd api-gateway
mvn spring-boot:run
# Wait until: "Started ApiGatewayApplication" (port 8080)

# Terminal 4 - Auth Service
cd auth-service
mvn spring-boot:run
# Wait until: "Started AuthServiceApplication" (port 8082)

# Terminal 5 - Order Service
cd order-service
mvn spring-boot:run
# Wait until: "Started OrderServiceApplication" (port 8081)

# Terminal 6 - Delivery Service
cd delivery-service
mvn spring-boot:run
# Wait until: "Started DeliveryServiceApplication" (port 8083)

# Terminal 7 - PostgreSQL Service
cd postgresql-service
mvn spring-boot:run
# Wait until: "Started PostgresqlServiceApplication" (port 8084)

# Terminal 8 - Frontend Service (React)
cd frontend-service/src/main/webapp
npm install
npm run dev
# React dev server starts on port 3000
```

---

## Testing the Frontend

### Option 1: Development Mode (Recommended for Testing)

```bash
cd frontend-service/src/main/webapp

# Install dependencies (first time only)
npm install

# Start React development server
npm run dev

# Open browser: http://localhost:3000
```

### Option 2: Production Build

```bash
cd frontend-service/src/main/webapp

# Build React app (output to src/main/resources/static)
npm run build

# Start Spring Boot (serves React build)
cd ../../..
mvn spring-boot:run

# Open browser: http://localhost:8090
```

### Frontend Testing Scenarios

#### 1. **User Registration**
- Navigate to: http://localhost:3000/register
- Fill in the form:
  - Username: `testuser`
  - Email: `test@example.com`
  - Password: `password123`
  - Role: Select `RESTAURANT`
- Click "Register"
- Should redirect to login page

#### 2. **User Login**
- Navigate to: http://localhost:3000/login
- Try demo credentials:
  - **Restaurant User**: `restaurant / password123`
  - **Supplier User**: `supplier / password123`
  - **Admin User**: `admin / admin123`
- Click "Login"
- Should redirect to Dashboard

#### 3. **Create Order**
- After login, navigate to "Orders" page
- Click "+ Create New Order"
- Fill in order details:
  - Plant ID: `1`
  - Plant Name: `Main Restaurant`
  - Supplier ID: `1`
  - Supplier Name: `ABC Supplier`
  - Order Type: `REGULAR`
  - Status: `PENDING`
- Click "Create Order"
- Order should appear in the list

#### 4. **Update Order Status**
- Find a PENDING order
- Click "Confirm" button
- Status should change to CONFIRMED
- Click "Start" to change to IN_PROGRESS
- Click "Complete" to change to COMPLETED

#### 5. **Delete Order**
- Click "Delete" button on any order
- Confirm the deletion
- Order should be removed from the list

---

## Testing Individual Services

### 1. Eureka Server (Service Discovery)

```bash
# Check Eureka Dashboard
open http://localhost:8761

# You should see registered services:
# - API-GATEWAY
# - AUTH-SERVICE
# - ORDER-SERVICE
# - DELIVERY-SERVICE
# - FRONTEND-SERVICE
```

### 2. API Gateway

```bash
# Test Gateway health
curl http://localhost:8080/actuator/health

# Expected response:
# {"status":"UP"}
```

### 3. Auth Service

#### Register a new user:
```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "password123",
    "email": "test@example.com",
    "role": "RESTAURANT"
  }'
```

#### Login:
```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "password123"
  }'

# Expected response:
# {
#   "token": "Bearer <uuid>",
#   "username": "testuser",
#   "email": "test@example.com",
#   "role": "RESTAURANT",
#   "userId": 1
# }

# Save the token for subsequent requests!
export TOKEN="Bearer <your-token-here>"
```

### 4. Order Service

#### Create an order:
```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -H "Authorization: $TOKEN" \
  -d '{
    "plantId": 1,
    "supplierId": 1,
    "plantName": "Main Restaurant",
    "supplierName": "ABC Supplier",
    "orderType": "REGULAR",
    "orderStatus": "PENDING",
    "orderDate": "2024-01-15T10:00:00"
  }'
```

#### Get all orders:
```bash
curl http://localhost:8080/orders \
  -H "Authorization: $TOKEN"
```

#### Get order by ID:
```bash
curl http://localhost:8080/orders/1 \
  -H "Authorization: $TOKEN"
```

#### Update order status:
```bash
curl -X PUT "http://localhost:8080/orders/1/status?status=CONFIRMED" \
  -H "Authorization: $TOKEN"
```

#### Delete an order:
```bash
curl -X DELETE http://localhost:8080/orders/1 \
  -H "Authorization: $TOKEN"
```

### 5. Delivery Service

#### Create a delivery:
```bash
curl -X POST http://localhost:8080/deliveries \
  -H "Content-Type: application/json" \
  -H "Authorization: $TOKEN" \
  -d '{
    "plantId": 1,
    "supplierId": 1,
    "plantName": "Main Restaurant",
    "supplierName": "ABC Supplier",
    "orderType": "REGULAR",
    "deliveryStatus": "PENDING",
    "deliveryDate": "2024-01-20T14:00:00"
  }'
```

#### Get all deliveries:
```bash
curl http://localhost:8080/deliveries \
  -H "Authorization: $TOKEN"
```

### 6. PostgreSQL Service

#### Create a database:
```bash
curl -X POST http://localhost:8080/postgresql/databases \
  -H "Content-Type: application/json" \
  -H "Authorization: $TOKEN" \
  -d '{
    "databaseName": "test_db",
    "host": "localhost",
    "port": 5432,
    "username": "postgres",
    "password": "postgres"
  }'
```

#### Test database connection:
```bash
curl -X POST http://localhost:8080/postgresql/test-connection \
  -H "Content-Type: application/json" \
  -H "Authorization: $TOKEN" \
  -d '{
    "host": "localhost",
    "port": 5432,
    "database": "test_db",
    "username": "postgres",
    "password": "postgres"
  }'
```

---

## API Testing Examples (Postman)

### Import Collection

1. Create a new Postman collection named "Microservices"
2. Set base URL variable: `{{baseUrl}} = http://localhost:8080`
3. Set token variable after login: `{{token}} = Bearer <your-token>`

### Sample Requests

#### 1. Register User
```
POST {{baseUrl}}/auth/register
Content-Type: application/json

{
  "username": "restaurant1",
  "password": "password123",
  "email": "restaurant1@example.com",
  "role": "RESTAURANT"
}
```

#### 2. Login
```
POST {{baseUrl}}/auth/login
Content-Type: application/json

{
  "username": "restaurant1",
  "password": "password123"
}

// Save token from response to {{token}} variable
```

#### 3. Create Order
```
POST {{baseUrl}}/orders
Authorization: {{token}}
Content-Type: application/json

{
  "plantId": 1,
  "supplierId": 1,
  "plantName": "Main Restaurant",
  "supplierName": "ABC Supplier",
  "orderType": "REGULAR",
  "orderStatus": "PENDING",
  "orderDate": "2024-01-15T10:00:00"
}
```

---

## Monitoring & Observability

### 1. Prometheus Metrics
```bash
# Open Prometheus UI
open http://localhost:9090

# Example queries:
# - http_server_requests_seconds_count
# - jvm_memory_used_bytes
# - system_cpu_usage
```

### 2. Grafana Dashboards
```bash
# Open Grafana
open http://localhost:3000

# Login: admin / admin
# Add Prometheus datasource: http://prometheus:9090
# Import JVM dashboard (ID: 4701)
```

### 3. Zipkin Tracing
```bash
# Open Zipkin UI
open http://localhost:9411

# Search for traces by service name
# View request flow across microservices
```

### 4. ELK Stack (Logs)
```bash
# Open Kibana
open http://localhost:5601

# Create index pattern: logstash-*
# View logs from all microservices
```

---

## Kubernetes Testing

### 1. Create Kubernetes Cluster
```bash
# Create kind cluster
kind create cluster --name microservices-cluster
```

### 2. Build Docker Images
```bash
# Build all images
./build-images.sh

# Or build individually
docker build -t eureka-server:latest ./eureka-server
docker build -t config-server:latest ./config-server
docker build -t api-gateway:latest ./api-gateway
docker build -t auth-service:latest ./auth-service
docker build -t order-service:latest ./order-service
docker build -t frontend-service:latest ./frontend-service
```

### 3. Load Images to Kind
```bash
# Load images into kind cluster
kind load docker-image eureka-server:latest --name microservices-cluster
kind load docker-image config-server:latest --name microservices-cluster
kind load docker-image api-gateway:latest --name microservices-cluster
kind load docker-image auth-service:latest --name microservices-cluster
kind load docker-image order-service:latest --name microservices-cluster
kind load docker-image frontend-service:latest --name microservices-cluster
```

### 4. Deploy to Kubernetes
```bash
# Deploy all services
./deploy-k8s.sh

# Or deploy individually
kubectl apply -f k8s/mysql-deployment.yaml
kubectl apply -f k8s/redis-deployment.yaml
kubectl apply -f k8s/eureka-server-deployment.yaml
kubectl apply -f k8s/config-server-deployment.yaml
kubectl apply -f k8s/api-gateway-deployment.yaml
kubectl apply -f k8s/auth-service-deployment.yaml
kubectl apply -f k8s/order-service-deployment.yaml
kubectl apply -f k8s/frontend-service-deployment.yaml
```

### 5. Check Deployment Status
```bash
# Check all pods
kubectl get pods

# Check services
kubectl get svc

# Check deployments
kubectl get deployments

# View logs
kubectl logs -f <pod-name>

# Describe pod (troubleshooting)
kubectl describe pod <pod-name>
```

### 6. Port Forward for Testing
```bash
# Forward API Gateway
kubectl port-forward svc/api-gateway-service 8080:8080

# Forward Eureka
kubectl port-forward svc/eureka-server-service 8761:8761

# Forward Frontend
kubectl port-forward svc/frontend-service 8090:8090
```

---

## Troubleshooting

### Common Issues

#### 1. **Port Already in Use**
```bash
# Find process using port
lsof -i :8080

# Kill process
kill -9 <PID>
```

#### 2. **Service Not Registering with Eureka**
- Check Eureka server is running on port 8761
- Verify `eureka.client.service-url` in application.yml
- Wait 30 seconds for registration to complete

#### 3. **Database Connection Error**
```bash
# Check MySQL/PostgreSQL is running
docker ps | grep mysql
docker ps | grep postgres

# Restart database
docker restart mysql
docker restart postgresql
```

#### 4. **Auth Token Invalid**
- Token expires after some time
- Login again to get new token
- Check Authorization header format: `Bearer <token>`

#### 5. **React App Not Loading**
```bash
# Rebuild React app
cd frontend-service/src/main/webapp
npm install
npm run build

# Clear browser cache
# Or use incognito mode
```

#### 6. **Kubernetes Pods CrashLoopBackOff**
```bash
# Check logs
kubectl logs <pod-name>

# Check events
kubectl describe pod <pod-name>

# Common causes:
# - Database not ready
# - Config server not accessible
# - Missing environment variables
```

---

## Performance Testing

### Using Apache Bench (ab)
```bash
# Install ab (comes with Apache)
# macOS: brew install httpd

# Test order creation endpoint
ab -n 1000 -c 10 -p order.json -T application/json \
  -H "Authorization: $TOKEN" \
  http://localhost:8080/orders

# -n: Number of requests
# -c: Concurrent requests
# -p: POST data file
```

### Using wrk
```bash
# Install wrk
brew install wrk

# Test GET endpoint
wrk -t4 -c100 -d30s http://localhost:8080/orders \
  -H "Authorization: $TOKEN"

# -t: Threads
# -c: Connections
# -d: Duration
```

---

## Test Data Setup

### Create Test Users
```bash
# Restaurant user
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"restaurant","password":"password123","email":"restaurant@test.com","role":"RESTAURANT"}'

# Supplier user
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"supplier","password":"password123","email":"supplier@test.com","role":"SUPPLIER"}'

# Admin user
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123","email":"admin@test.com","role":"ADMIN"}'
```

---

## Success Criteria

✅ All services registered in Eureka Dashboard  
✅ API Gateway responding on port 8080  
✅ User can register and login via frontend  
✅ User can create orders via frontend  
✅ Order status can be updated  
✅ Monitoring dashboards accessible (Grafana, Prometheus, Zipkin)  
✅ All Kubernetes pods in Running state  

---

## Support

If you encounter issues:
1. Check service logs
2. Verify all prerequisites are installed
3. Ensure Docker containers are running
4. Check Eureka dashboard for service registration
5. Review application.yml configurations

For more information, see:
- `README.md` - Project overview
- `ARCHITECTURE.md` - System architecture
- `K8S-DEPLOYMENT-GUIDE.md` - Kubernetes deployment details

---

**Happy Testing! 🚀**

