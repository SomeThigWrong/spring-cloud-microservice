# How to Access & Login to Your Application 🚀

## ✅ All Services Running!

```
✅ Eureka Server - Service Discovery
✅ MySQL Database - Data Storage
✅ Redis Cache - Caching
✅ Auth Service - Authentication
✅ Order Service - Orders Management
✅ API Gateway - Entry Point
✅ Frontend Service - Web UI
```

---

## 🌐 Method 1: Access via Web UI (Recommended)

### Step 1: Port Forward the Frontend Service

Open a terminal and run:

```bash
kubectl port-forward svc/frontend-service 8090:8090
```

Keep this terminal window open!

### Step 2: Access the Application

Open your browser and go to:

**http://localhost:8090**

This will load your frontend web application where you can login and interact with the system.

---

## 🔌 Method 2: Access via API Gateway

### Step 1: Port Forward the API Gateway

Open a terminal and run:

```bash
kubectl port-forward svc/api-gateway-service 8080:8080
```

Keep this terminal window open!

### Step 2: Access the Application

Open your browser and go to:

**http://localhost:8080**

The API Gateway routes requests to all backend services:
- `/auth/**` → Auth Service
- `/orders/**` → Order Service  
- `/**` → Frontend Service (catch-all)

---

## 🔐 Method 3: Direct API Testing

### Option A: Using curl (Terminal)

```bash
# 1. First, port-forward the API Gateway
kubectl port-forward svc/api-gateway-service 8080:8080

# 2. In another terminal, test the login endpoint
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'

# 3. Check health
curl http://localhost:8080/actuator/health

# 4. Test auth service directly
curl http://localhost:8080/auth/actuator/health

# 5. Test order service
curl http://localhost:8080/orders/actuator/health
```

### Option B: Using Postman

1. **Port forward the API Gateway:**
   ```bash
   kubectl port-forward svc/api-gateway-service 8080:8080
   ```

2. **Create a new POST request in Postman:**
   - **URL**: `http://localhost:8080/auth/login`
   - **Method**: POST
   - **Headers**: 
     - `Content-Type: application/json`
   - **Body** (raw JSON):
     ```json
     {
       "username": "admin",
       "password": "admin123"
     }
     ```

3. **Click Send** to test the login!

### Option C: Using Python

```python
import requests

# Login
url = "http://localhost:8080/auth/login"
payload = {
    "username": "admin",
    "password": "admin123"
}
response = requests.post(url, json=payload)
print(response.json())
```

---

## 🔍 Method 4: View Service Registry (Eureka Dashboard)

See all registered microservices:

```bash
# Port forward Eureka
kubectl port-forward svc/eureka-server-service 8761:8761
```

Then open in browser:

**http://localhost:8761**

You'll see all services registered:
- API-GATEWAY
- AUTH-SERVICE
- ORDER-SERVICE
- FRONTEND-SERVICE

---

## 🎯 Complete Setup (All Services at Once)

Want to access everything? Run these commands in **separate terminal windows**:

**Terminal 1 - Frontend:**
```bash
kubectl port-forward svc/frontend-service 8090:8090
```

**Terminal 2 - API Gateway:**
```bash
kubectl port-forward svc/api-gateway-service 8080:8080
```

**Terminal 3 - Eureka Dashboard:**
```bash
kubectl port-forward svc/eureka-server-service 8761:8761
```

**Terminal 4 - Direct Auth Service (optional):**
```bash
kubectl port-forward svc/auth-service 8082:8082
```

Then access:
- **Frontend UI**: http://localhost:8090
- **API Gateway**: http://localhost:8080
- **Eureka Dashboard**: http://localhost:8761
- **Auth Service**: http://localhost:8082

---

## 📝 Default Credentials

Based on your configuration:

```
Username: admin
Password: admin123
```

These are defined in your auth-service application.yml:
```yaml
spring:
  security:
    user:
      name: admin
      password: admin123
```

---

## 🧪 Testing the Complete Flow

### Test 1: Login via API

```bash
# Port forward API Gateway
kubectl port-forward svc/api-gateway-service 8080:8080

# Test login
curl -v -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "admin123"}'
```

### Test 2: Access Frontend

```bash
# Port forward Frontend
kubectl port-forward svc/frontend-service 8090:8090

# Open browser
# http://localhost:8090
```

### Test 3: Check All Services in Eureka

```bash
# Port forward Eureka
kubectl port-forward svc/eureka-server-service 8761:8761

# Open browser
# http://localhost:8761

# You should see all 4 microservices registered
```

---

## 🔧 Troubleshooting

### Can't Access the Application?

1. **Check all pods are running:**
   ```bash
   kubectl get pods
   ```
   All should show `1/1 Running`

2. **Check port-forward is active:**
   - Make sure the terminal with `kubectl port-forward` is still running
   - Look for "Forwarding from 127.0.0.1:XXXX"

3. **Check service endpoints:**
   ```bash
   kubectl get endpoints
   ```

4. **View logs:**
   ```bash
   # Frontend logs
   kubectl logs -f $(kubectl get pods -l app=frontend-service -o jsonpath='{.items[0].metadata.name}')
   
   # API Gateway logs
   kubectl logs -f $(kubectl get pods -l app=api-gateway -o jsonpath='{.items[0].metadata.name}')
   
   # Auth Service logs
   kubectl logs -f $(kubectl get pods -l app=auth-service -o jsonpath='{.items[0].metadata.name}')
   ```

### Login Not Working?

1. **Check Auth Service is running:**
   ```bash
   kubectl get pods -l app=auth-service
   ```

2. **Test Auth Service health:**
   ```bash
   kubectl port-forward svc/auth-service 8082:8082
   curl http://localhost:8082/actuator/health
   ```

3. **Check database connectivity:**
   ```bash
   kubectl exec -it $(kubectl get pods -l app=mysql -o jsonpath='{.items[0].metadata.name}') -- mysql -u root -proot
   USE auth_db;
   SHOW TABLES;
   ```

---

## 🌟 Quick Start (TL;DR)

**Fastest way to login:**

```bash
# Terminal 1
kubectl port-forward svc/frontend-service 8090:8090

# Then open browser: http://localhost:8090
# Use: admin / admin123
```

**Or via API:**

```bash
# Terminal 1
kubectl port-forward svc/api-gateway-service 8080:8080

# Terminal 2
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "admin123"}'
```

---

## 🎉 Success!

Your microservices application is now fully operational and ready for testing!

For more details on testing different features, see `TESTING-YOUR-APP.md`.

