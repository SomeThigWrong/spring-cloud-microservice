# Complete Guide: Login → Access Orders 🔐➡️📦

## Method 1: Using the Web UI (Browser) - Easiest! 🌐

### Step 1: Open the Frontend Application

Make sure your port forwarding is active, then open your browser:

**http://localhost:8090**

### Step 2: Navigate to Orders

Once the page loads, you'll see navigation links. Click on:

**"Orders"** link

This will take you to: **http://localhost:8090/orders**

---

## Method 2: Direct API Access (No Login UI Yet)

Your application uses token-based authentication. Here's how to login and access orders via API:

### Step 1: Login and Get Token

```bash
# Login to get authentication token
curl -X POST http://localhost:8080/auth/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123",
    "email": "admin@example.com"
  }' -v
```

This will return a response with a token like:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "username": "admin",
  "role": "ADMIN"
}
```

### Step 2: Save the Token

```bash
# Save token to a variable
TOKEN="your-token-here"
```

### Step 3: Access Orders with Token

```bash
# Get all orders
curl -X GET http://localhost:8080/orders \
  -H "Authorization: Bearer $TOKEN"

# Get a specific order
curl -X GET http://localhost:8080/orders/1 \
  -H "Authorization: Bearer $TOKEN"

# Create a new order
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "plantId": "plant-001",
    "supplierId": "supplier-001",
    "productName": "Fresh Vegetables",
    "quantity": 100,
    "status": "PENDING"
  }'
```

---

## Method 3: Complete Flow - Step by Step

### Using curl (Terminal)

**1. First, register a new user (optional):**

```bash
curl -X POST http://localhost:8080/auth/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "password": "test123",
    "email": "test@example.com",
    "role": "ADMIN"
  }'
```

**2. Login to get your token:**

```bash
curl -X POST http://localhost:8080/auth/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123",
    "email": "admin@example.com"
  }' | jq -r '.token' > token.txt

# Load token
TOKEN=$(cat token.txt)
echo "Token: $TOKEN"
```

**3. Access orders:**

```bash
# View all orders
curl http://localhost:8080/orders \
  -H "Authorization: Bearer $TOKEN" | jq

# Get orders by status
curl http://localhost:8080/orders/status/PENDING \
  -H "Authorization: Bearer $TOKEN" | jq
```

---

## Method 4: Using Postman - Visual Guide

### Step 1: Login

1. **Create a new POST request**
   - URL: `http://localhost:8080/auth/auth/login`
   - Method: `POST`
   - Headers: `Content-Type: application/json`
   - Body (raw JSON):
     ```json
     {
       "username": "admin",
       "password": "admin123",
       "email": "admin@example.com"
     }
     ```

2. **Click "Send"**

3. **Copy the token** from the response

### Step 2: Access Orders

1. **Create a new GET request**
   - URL: `http://localhost:8080/orders`
   - Method: `GET`
   - Headers:
     - `Authorization: Bearer YOUR_TOKEN_HERE`

2. **Click "Send"** to see all orders

---

## Quick Test Script

Let me create a test script for you:

```bash
#!/bin/bash

echo "🔐 Step 1: Logging in..."
LOGIN_RESPONSE=$(curl -s -X POST http://localhost:8080/auth/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123",
    "email": "admin@example.com"
  }')

echo "Response: $LOGIN_RESPONSE"

# Extract token (requires jq)
TOKEN=$(echo $LOGIN_RESPONSE | jq -r '.token')

if [ "$TOKEN" != "null" ] && [ -n "$TOKEN" ]; then
    echo "✅ Login successful!"
    echo "Token: $TOKEN"
    echo ""
    echo "📦 Step 2: Fetching orders..."
    
    curl -X GET http://localhost:8080/orders \
      -H "Authorization: Bearer $TOKEN" \
      -H "Content-Type: application/json" | jq
    
    echo ""
    echo "✅ Orders fetched successfully!"
else
    echo "❌ Login failed. Check your credentials."
fi
```

---

## Available Order Endpoints

Once you have your authentication token, you can use these endpoints:

| Method | Endpoint | Description |
|--------|----------|-------------|
| `GET` | `/orders` | Get all orders |
| `GET` | `/orders/{id}` | Get specific order by ID |
| `POST` | `/orders` | Create new order |
| `GET` | `/orders/plant/{plantId}` | Get orders by plant ID |
| `GET` | `/orders/supplier/{supplierId}` | Get orders by supplier ID |
| `GET` | `/orders/status/{status}` | Get orders by status |

All endpoints require:
- Header: `Authorization: Bearer YOUR_TOKEN`

---

## Frontend Navigation

Your frontend has these navigation links:

1. **Home** - http://localhost:8090/
2. **Orders** - http://localhost:8090/orders
3. **Deliveries** - http://localhost:8090/deliveries
4. **Returns** - http://localhost:8090/returns
5. **Complaints** - http://localhost:8090/complaints

Simply click on "Orders" in the navigation menu!

---

## Troubleshooting

### "Unauthorized" or "401 Error"

Make sure you:
1. Successfully logged in and got a token
2. Include the token in the `Authorization` header
3. Format: `Authorization: Bearer YOUR_TOKEN`

### Can't Access Orders

1. **Check port forwarding is active:**
   ```bash
   ps aux | grep "kubectl port-forward"
   ```

2. **Verify services are running:**
   ```bash
   kubectl get pods
   ```

3. **Check API Gateway:**
   ```bash
   curl http://localhost:8080/actuator/health
   ```

4. **Check Auth Service:**
   ```bash
   curl http://localhost:8082/actuator/health
   ```

### No Orders Showing

Orders might be empty initially. Create a test order:

```bash
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $TOKEN" \
  -d '{
    "plantId": "plant-001",
    "supplierId": "supplier-001", 
    "productName": "Test Product",
    "quantity": 10,
    "status": "PENDING"
  }'
```

---

## Complete Example Flow

```bash
# 1. Make sure port forwarding is active
ps aux | grep "kubectl port-forward"

# 2. Login
curl -X POST http://localhost:8080/auth/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "admin", "password": "admin123", "email": "admin@example.com"}'

# 3. Copy the token from response

# 4. Access orders (replace YOUR_TOKEN)
curl http://localhost:8080/orders \
  -H "Authorization: Bearer YOUR_TOKEN"

# Or just open the browser:
# http://localhost:8090/orders
```

---

## 🎯 **Quickest Way:**

**Just open your browser and go to:**

1. **http://localhost:8090** (Frontend home page)
2. **Click "Orders"** in the navigation

That's it! The frontend will handle the routing through the API Gateway.

---

## 📝 Notes

- Default credentials: `admin` / `admin123`
- Token expires after some time (you'll need to login again)
- All API calls go through the API Gateway (port 8080)
- Frontend communicates with backend services through the gateway

**You're all set! Navigate to http://localhost:8090/orders to see the orders page! 🚀**

