# Testing Your Microservices Application

## Current System Status

Your microservices are now running successfully on Kubernetes (KIND)!

### Running Services:
- ✅ **Eureka Server** (Service Discovery) - Port 8761
- ✅ **MySQL Database** - Port 3306
- ✅ **Redis Cache** - Port 6379
- ✅ **Auth Service** - Port 8082
- ✅ **Order Service** - Port 8081
- ✅ **API Gateway** - Port 8080 (External: 30080)
- ⏳ **Frontend Service** - Port 8090 (External: 30090) - Starting up

## How to Access Your Services

### 1. Access via API Gateway (Recommended)

The API Gateway is exposed via NodePort 30080. First, get your KIND cluster's address:

```bash
# Get the API Gateway service URL
kubectl get svc api-gateway-service

# For KIND, you need to port-forward
kubectl port-forward svc/api-gateway-service 8080:8080
```

Then access in your browser or with curl:
- **API Gateway**: http://localhost:8080

### 2. Test Service Discovery (Eureka)

```bash
# Port forward Eureka
kubectl port-forward svc/eureka-server-service 8761:8761
```

Then open in browser:
- **Eureka Dashboard**: http://localhost:8761

You should see all services registered:
- API-GATEWAY
- AUTH-SERVICE
- ORDER-SERVICE
- FRONTEND-SERVICE

### 3. Test Individual Services

#### Auth Service

```bash
# Port forward
kubectl port-forward svc/auth-service 8082:8082

# Check health
curl http://localhost:8082/actuator/health

# Test endpoints (through API Gateway)
kubectl port-forward svc/api-gateway-service 8080:8080
curl http://localhost:8080/auth/login
```

#### Order Service

```bash
# Port forward
kubectl port-forward svc/order-service 8081:8081

# Check health
curl http://localhost:8081/actuator/health

# Test endpoints (through API Gateway)
kubectl port-forward svc/api-gateway-service 8080:8080
curl http://localhost:8080/orders
```

### 4. Test via API Gateway Routes

Once you have the API Gateway port-forwarded:

```bash
kubectl port-forward svc/api-gateway-service 8080:8080
```

Available routes:
- **Auth Service**: `http://localhost:8080/auth/**`
- **Order Service**: `http://localhost:8080/orders/**`
- **Frontend**: `http://localhost:8080/` (catch-all)

### 5. Check Logs

```bash
# Check specific service logs
kubectl logs -f pod/<pod-name>

# Check API Gateway logs
kubectl logs -f $(kubectl get pods -l app=api-gateway -o jsonpath='{.items[0].metadata.name}')

# Check Auth Service logs
kubectl logs -f $(kubectl get pods -l app=auth-service -o jsonpath='{.items[0].metadata.name}')

# Check Order Service logs
kubectl logs -f $(kubectl get pods -l app=order-service -o jsonpath='{.items[0].metadata.name}')
```

## Testing Scenarios

### Test 1: Service Discovery

```bash
# Port forward Eureka
kubectl port-forward svc/eureka-server-service 8761:8761

# Visit http://localhost:8761
# You should see all services registered
```

### Test 2: Database Connectivity

```bash
# Connect to MySQL
kubectl exec -it $(kubectl get pods -l app=mysql -o jsonpath='{.items[0].metadata.name}') -- mysql -u root -proot

# Inside MySQL:
SHOW DATABASES;
# You should see: auth_db, order_db

# Check tables
USE auth_db;
SHOW TABLES;

USE order_db;
SHOW TABLES;
```

### Test 3: Redis Cache

```bash
# Connect to Redis
kubectl exec -it $(kubectl get pods -l app=redis -o jsonpath='{.items[0].metadata.name}') -- redis-cli

# Inside Redis:
PING
# Should respond: PONG

KEYS *
# Shows all keys in Redis
```

### Test 4: API Gateway Routing

```bash
# Port forward API Gateway
kubectl port-forward svc/api-gateway-service 8080:8080

# Test health endpoint
curl http://localhost:8080/actuator/health

# Test auth route
curl http://localhost:8080/auth/login

# Test orders route
curl http://localhost:8080/orders
```

### Test 5: End-to-End Flow

```bash
# 1. Port forward API Gateway
kubectl port-forward svc/api-gateway-service 8080:8080

# 2. Create an order (example)
curl -X POST http://localhost:8080/orders \
  -H "Content-Type: application/json" \
  -d '{
    "productId": "123",
    "quantity": 2,
    "userId": "user1"
  }'

# 3. Get all orders
curl http://localhost:8080/orders

# 4. Login to auth service
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "username": "admin",
    "password": "admin123"
  }'
```

## Monitoring & Debugging

### Check All Pods Status

```bash
kubectl get pods
```

### Check Pod Details

```bash
kubectl describe pod/<pod-name>
```

### Check Service Endpoints

```bash
kubectl get endpoints
```

### Check Recent Events

```bash
kubectl get events --sort-by='.lastTimestamp'
```

### Restart a Service

```bash
# Restart by deleting the pod (it will auto-recreate)
kubectl delete pod/<pod-name>

# Or rollout restart
kubectl rollout restart deployment/<deployment-name>
```

## Common Issues & Solutions

### Issue: Pod is CrashLoopBackOff

```bash
# Check logs
kubectl logs <pod-name>

# Check previous logs if pod restarted
kubectl logs <pod-name> --previous
```

### Issue: Service Not Accessible

```bash
# Check if service exists
kubectl get svc

# Check if endpoints are ready
kubectl get endpoints

# Port-forward to test directly
kubectl port-forward svc/<service-name> <local-port>:<service-port>
```

### Issue: Database Connection Failed

```bash
# Check MySQL is running
kubectl get pods -l app=mysql

# Test MySQL connection
kubectl exec -it $(kubectl get pods -l app=mysql -o jsonpath='{.items[0].metadata.name}') -- mysql -u root -proot -e "SELECT 1"
```

## Next Steps

1. **Add More Services**: Deploy other microservices like delivery-service, return-goods-service, etc.

2. **Set Up Ingress**: For production-like access instead of port-forwarding

3. **Add Monitoring**: Deploy Prometheus & Grafana for metrics

4. **Add Logging**: Deploy ELK stack for centralized logging

5. **Add Tracing**: Deploy Zipkin for distributed tracing

6. **Configure Persistence**: Add PersistentVolumes for MySQL and Redis

## Quick Reference

```bash
# View all resources
kubectl get all

# Delete everything
kubectl delete deployment --all
kubectl delete svc --all

# Redeploy
kubectl apply -f k8s/

# Scale a service
kubectl scale deployment/auth-service --replicas=3

# Get cluster info
kubectl cluster-info
```

## Useful Commands

```bash
# Watch pods in real-time
watch kubectl get pods

# Get logs from multiple pods
kubectl logs -l app=api-gateway --tail=50

# Execute command in pod
kubectl exec -it <pod-name> -- /bin/sh

# Copy files from pod
kubectl cp <pod-name>:/path/to/file ./local-file

# Port forward multiple services
kubectl port-forward svc/api-gateway-service 8080:8080 &
kubectl port-forward svc/eureka-server-service 8761:8761 &
```

## Success! 🎉

Your microservices application is now running on Kubernetes. Start testing with the API Gateway and explore the different services!

