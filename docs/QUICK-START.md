# 🚀 Quick Start Guide

Get the microservices system up and running in minutes!

## Prerequisites Check

```bash
# Check Java version (need 17+)
java -version

# Check Maven version (need 3.6+)
mvn -version

# Check Docker is running
docker --version
docker ps

# Check Node.js (need 18+)
node --version
npm --version
```

---

## 5-Minute Setup

### Step 1: Start Infrastructure (1 minute)

```bash
# Navigate to project root
cd /Users/lebaocuong/spring-cloud-microservices

# Start all infrastructure services
docker-compose up -d

# Verify services are running
docker ps
```

You should see: MySQL, PostgreSQL, Redis, Kafka, Zookeeper, Elasticsearch, Kibana, Prometheus, Grafana, Zipkin

### Step 2: Build Services (2 minutes)

```bash
# Build all microservices
mvn clean install -DskipTests
```

### Step 3: Start Core Services (2 minutes)

Open 4 terminal windows and run:

**Terminal 1 - Eureka Server:**
```bash
cd eureka-server && mvn spring-boot:run
```
Wait for: `Started EurekaServerApplication` (port 8761)

**Terminal 2 - Config Server:**
```bash
cd config-server && mvn spring-boot:run
```
Wait for: `Started ConfigServerApplication` (port 8888)

**Terminal 3 - API Gateway:**
```bash
cd api-gateway && mvn spring-boot:run
```
Wait for: `Started ApiGatewayApplication` (port 8080)

**Terminal 4 - Auth Service:**
```bash
cd auth-service && mvn spring-boot:run
```
Wait for: `Started AuthServiceApplication` (port 8082)

**Terminal 5 - Order Service:**
```bash
cd order-service && mvn spring-boot:run
```
Wait for: `Started OrderServiceApplication` (port 8081)

**Terminal 6 - Frontend (React):**
```bash
cd frontend-service/src/main/webapp
npm install
npm run dev
```
Wait for: `Local: http://localhost:3000`

---

## Test the System

### 1. Open Frontend

Navigate to: **http://localhost:3000**

You should see the login page! 🎉

### 2. Register a New User

- Click "Register here"
- Fill in:
  - Username: `testuser`
  - Email: `test@example.com`
  - Password: `password123`
  - Role: `RESTAURANT`
- Click "Register"

### 3. Login

- Use your credentials or demo account:
  - Username: `testuser`
  - Password: `password123`
- Click "Login"

### 4. Create an Order

- Navigate to "Orders" page
- Click "+ Create New Order"
- Fill in:
  - Plant ID: `1`
  - Plant Name: `Main Restaurant`
  - Supplier ID: `1`
  - Supplier Name: `ABC Supplier`
  - Order Type: `REGULAR`
- Click "Create Order"

### 5. View Monitoring Dashboards

- **Eureka Dashboard**: http://localhost:8761
- **Prometheus**: http://localhost:9090
- **Grafana**: http://localhost:3000 (admin/admin)
- **Zipkin**: http://localhost:9411
- **Kibana**: http://localhost:5601

---

## Test with API

### Register via API

```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "apiuser",
    "password": "password123",
    "email": "api@example.com",
    "role": "RESTAURANT"
  }'
```

### Login via API

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "apiuser",
    "password": "password123"
  }'
```

Save the token from response!

### Create Order via API

```bash
# Replace <TOKEN> with your actual token
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer <TOKEN>" \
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

### Get All Orders

```bash
curl http://localhost:8080/orders \
  -H "Authorization: Bearer <TOKEN>"
```

---

## Common Issues

### Port Already in Use

```bash
# Find and kill process using port 8080
lsof -i :8080
kill -9 <PID>
```

### Docker Not Running

```bash
# Start Docker Desktop
# Then verify:
docker ps
```

### React App Not Loading

```bash
# Reinstall dependencies
cd frontend-service/src/main/webapp
rm -rf node_modules
npm install
npm run dev
```

### Database Connection Error

```bash
# Restart MySQL
docker restart mysql

# Or restart all infrastructure
docker-compose restart
```

---

## Stop Everything

```bash
# Stop Spring Boot services (Ctrl+C in each terminal)

# Stop Docker infrastructure
docker-compose down

# Or stop individual containers
docker stop mysql postgresql redis kafka zookeeper
```

---

## Next Steps

1. ✅ Explore the Dashboard - All modules available
2. ✅ Create more orders - Test the workflow
3. ✅ Check monitoring - View metrics and traces
4. ✅ Test other services - Delivery, Returns, Complaints
5. ✅ Deploy to Kubernetes - See K8S-DEPLOYMENT-GUIDE.md

For detailed testing scenarios, see: **TESTING-GUIDE.md**

---

## Architecture Overview

```
┌─────────────────────────────────────────────────────────────┐
│                         Frontend (React)                     │
│                      http://localhost:3000                   │
└──────────────────────────┬──────────────────────────────────┘
                           │
                           ▼
┌─────────────────────────────────────────────────────────────┐
│                      API Gateway (8080)                      │
│                    Load Balancer & Router                    │
└─────┬──────────┬──────────┬──────────┬──────────────────────┘
      │          │          │          │
      ▼          ▼          ▼          ▼
  ┌────────┐ ┌────────┐ ┌────────┐ ┌────────┐
  │ Auth   │ │ Order  │ │Delivery│ │  ...   │
  │ (8082) │ │ (8081) │ │ (8083) │ │        │
  └────────┘ └────────┘ └────────┘ └────────┘
      │          │          │          │
      └──────────┴──────────┴──────────┘
                 │
                 ▼
      ┌──────────────────────┐
      │  Service Discovery   │
      │   Eureka (8761)      │
      └──────────────────────┘
```

---

## Support

- 📖 **Full Documentation**: See README.md
- 🧪 **Testing Guide**: See TESTING-GUIDE.md
- 🏗️ **Architecture**: See ARCHITECTURE.md
- ☸️ **Kubernetes**: See K8S-DEPLOYMENT-GUIDE.md

**Happy Coding! 🎉**

