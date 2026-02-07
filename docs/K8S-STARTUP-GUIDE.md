# 🚀 Kubernetes Deployment with Proper Startup Order

## What's New? ✨

I've created **improved Kubernetes deployments** that handle service dependencies properly:

### Key Improvements:

✅ **Init Containers** - Services wait for their dependencies before starting  
✅ **Health Checks** - Kubernetes knows when services are actually ready  
✅ **Startup Probes** - Handles slow-starting services (like Spring Boot)  
✅ **Readiness Probes** - Only routes traffic when service is ready  
✅ **Liveness Probes** - Restarts unhealthy containers  
✅ **Automatic Deployment Order** - Script deploys in correct sequence  
✅ **Wait Between Steps** - Ensures stability  

---

## How It Works 🔧

### 1. Init Containers

Each service has init containers that wait for dependencies:

```yaml
initContainers:
- name: wait-for-mysql
  command:
  - sh
  - -c
  - |
    until nc -z mysql-service 3306; do
      echo "MySQL is unavailable - sleeping"
      sleep 2
    done
```

**This means:**
- Auth Service waits for MySQL + Eureka
- Order Service waits for MySQL + Eureka
- API Gateway waits for Eureka
- Frontend waits for API Gateway

### 2. Health Checks

Three types of probes:

#### Startup Probe (For Initial Boot)
```yaml
startupProbe:
  httpGet:
    path: /actuator/health
    port: 8082
  failureThreshold: 40      # 40 attempts
  periodSeconds: 10         # Every 10 seconds
  # = Up to 400 seconds (6.7 minutes) to start
```

#### Readiness Probe (Traffic Routing)
```yaml
readinessProbe:
  httpGet:
    path: /actuator/health
    port: 8082
  initialDelaySeconds: 30
  periodSeconds: 5
```

#### Liveness Probe (Health Monitoring)
```yaml
livenessProbe:
  httpGet:
    path: /actuator/health
    port: 8082
  initialDelaySeconds: 120
  periodSeconds: 10
```

### 3. Deployment Order

The script deploys in this order:

```
1. MySQL (wait 180s + 10s buffer)
2. Redis (wait 120s + 5s buffer)
3. Eureka Server (wait 240s + 30s buffer)
4. Auth Service (wait 300s + 10s buffer)
5. Order Service (wait 300s + 10s buffer)
6. API Gateway (wait 240s + 15s buffer)
7. Frontend Service (wait 180s + 5s buffer)
```

---

## Quick Start 🚀

### Option 1: Use the Improved Script (Recommended)

```bash
# 1. Create kind cluster
kind create cluster --name microservices-cluster

# 2. Build and load images
cd /Users/lebaocuong/spring-cloud-microservices

# Build all services
mvn clean install -DskipTests

# Build Docker images
docker build -t mysql:8.0 -f k8s/Dockerfile.mysql . || docker pull mysql:8.0
docker build -t redis:7-alpine -f k8s/Dockerfile.redis . || docker pull redis:7-alpine
docker build -t eureka-server:latest ./eureka-server
docker build -t auth-service:latest ./auth-service
docker build -t order-service:latest ./order-service
docker build -t api-gateway:latest ./api-gateway
docker build -t frontend-service:latest ./frontend-service

# Load images to kind
kind load docker-image mysql:8.0 --name microservices-cluster
kind load docker-image redis:7-alpine --name microservices-cluster
kind load docker-image eureka-server:latest --name microservices-cluster
kind load docker-image auth-service:latest --name microservices-cluster
kind load docker-image order-service:latest --name microservices-cluster
kind load docker-image api-gateway:latest --name microservices-cluster
kind load docker-image frontend-service:latest --name microservices-cluster

# 3. Deploy everything (with proper ordering)
./deploy-k8s-improved.sh
```

### Option 2: Manual Deployment

```bash
# Deploy in order:
kubectl apply -f k8s/mysql-deployment-improved.yaml
kubectl wait --for=condition=available deployment/mysql --timeout=180s

kubectl apply -f k8s/redis-deployment-improved.yaml
kubectl wait --for=condition=available deployment/redis --timeout=120s

kubectl apply -f k8s/eureka-server-deployment-improved.yaml
kubectl wait --for=condition=available deployment/eureka-server --timeout=240s
sleep 30

kubectl apply -f k8s/auth-service-deployment-improved.yaml
kubectl wait --for=condition=available deployment/auth-service --timeout=300s

kubectl apply -f k8s/order-service-deployment-improved.yaml
kubectl wait --for=condition=available deployment/order-service --timeout=300s

kubectl apply -f k8s/api-gateway-deployment-improved.yaml
kubectl wait --for=condition=available deployment/api-gateway --timeout=240s

kubectl apply -f k8s/frontend-service-deployment-improved.yaml
kubectl wait --for=condition=available deployment/frontend-service --timeout=180s
```

---

## What Happens During Deployment 📊

### Phase 1: Infrastructure (MySQL, Redis)
```
MySQL Deployment
  ↓
Init: MySQL container starts
  ↓
Startup Probe: Check mysqladmin ping (30 attempts × 10s = 5 min max)
  ↓
Readiness Probe: Check MySQL connection
  ↓
✅ MySQL is Ready! Service receives traffic
```

### Phase 2: Eureka Server
```
Eureka Deployment
  ↓
Init: Eureka container starts
  ↓
Startup Probe: Check /actuator/health (30 attempts × 10s = 5 min max)
  ↓
Readiness Probe: Service is ready to register others
  ↓
✅ Eureka is Ready!
Wait 30s for full initialization
```

### Phase 3: Business Services (Auth, Order)
```
Auth Service Deployment
  ↓
Init Container: Wait for MySQL (nc -z mysql-service 3306)
  ↓
Init Container: Wait for Eureka (nc -z eureka-server-service 8761)
  ↓
Main Container: Auth service starts
  ↓
Startup Probe: Check /actuator/health (40 attempts × 10s = 6.7 min max)
  ↓
Readiness Probe: Service is ready for traffic
  ↓
Liveness Probe: Monitor ongoing health
  ↓
✅ Auth Service is Ready & Registered with Eureka!
```

### Phase 4: Gateway & Frontend
```
API Gateway Deployment
  ↓
Init Container: Wait for Eureka
  ↓
Main Container: Gateway starts, discovers services
  ↓
Health Checks: Startup → Readiness → Liveness
  ↓
✅ API Gateway is Ready!

Frontend Deployment
  ↓
Init Container: Wait for API Gateway
  ↓
Main Container: Frontend starts
  ↓
Health Checks complete
  ↓
✅ Frontend is Ready!
```

---

## Monitoring Deployment 🔍

### Watch All Pods
```bash
# Watch pods starting up
kubectl get pods -w

# You'll see:
# - Init containers running (Init:0/2, Init:1/2)
# - Main containers starting (PodInitializing)
# - Containers running but not ready (0/1)
# - Containers ready (1/1)
```

### Check Specific Service
```bash
# Get pod name
kubectl get pods -l app=auth-service

# Check logs
kubectl logs -f <pod-name>

# Check init container logs
kubectl logs <pod-name> -c wait-for-mysql
kubectl logs <pod-name> -c wait-for-eureka

# Describe pod (see events)
kubectl describe pod <pod-name>
```

### Check Service Registration
```bash
# Port forward Eureka
kubectl port-forward svc/eureka-server-service 8761:8761

# Open browser
open http://localhost:8761
```

---

## Troubleshooting 🛠️

### Problem: Service Stuck in "Init" State

```bash
# Check which init container is waiting
kubectl get pods

# Example output:
# auth-service-xxx   Init:0/2   0/1

# Check init container logs
kubectl logs auth-service-xxx -c wait-for-mysql
kubectl logs auth-service-xxx -c wait-for-eureka
```

**Solution**: The dependency isn't ready yet. Check the dependency:
```bash
kubectl get pods -l app=mysql
kubectl logs -l app=mysql
```

### Problem: Pod in "CrashLoopBackOff"

```bash
# Check main container logs
kubectl logs <pod-name>

# Check previous logs (from crashed container)
kubectl logs <pod-name> --previous

# Common causes:
# - Database connection failed
# - Missing environment variables
# - Configuration errors
```

**Solution**: Fix the configuration and redeploy:
```bash
kubectl delete deployment <service-name>
kubectl apply -f k8s/<service-name>-deployment-improved.yaml
```

### Problem: Service Not Ready (0/1)

```bash
# Check readiness probe
kubectl describe pod <pod-name>

# Look for:
# - Readiness probe failed
# - Events section shows errors
```

**Solution**: 
- Startup probe may need more time (increase `failureThreshold`)
- Check if `/actuator/health` endpoint is working
- Verify port is correct

### Problem: Services Can't Connect to Each Other

```bash
# Test service connectivity from a pod
kubectl run test --image=busybox -it --rm -- sh

# Inside the pod:
nc -z mysql-service 3306
nc -z eureka-server-service 8761
```

**Solution**: Check service names and ports in deployment files

---

## Time Estimates ⏱️

Based on the improved deployment:

| Phase | Services | Estimated Time |
|-------|----------|----------------|
| 1 | MySQL, Redis | 3-4 minutes |
| 2 | Eureka Server | 3-4 minutes |
| 3 | Auth, Order Services | 5-7 minutes |
| 4 | Gateway, Frontend | 3-4 minutes |
| **Total** | | **15-20 minutes** |

**Why so long?**
- Spring Boot takes time to start
- Services wait for dependencies
- Health checks verify readiness
- Better to be slow and stable than fast and broken!

---

## Access the Application 🌐

### Get Node IP
```bash
kubectl get nodes -o wide
# Note the INTERNAL-IP
```

### Access Services
```bash
# Frontend (with NodePort)
http://<node-ip>:30090

# API Gateway (with NodePort)
http://<node-ip>:30080

# Or use port forwarding
kubectl port-forward svc/frontend-service 8090:8090
kubectl port-forward svc/api-gateway-service 8080:8080
kubectl port-forward svc/eureka-server-service 8761:8761

# Then access:
# Frontend: http://localhost:8090
# API Gateway: http://localhost:8080
# Eureka: http://localhost:8761
```

---

## Cleanup 🧹

```bash
# Delete all deployments
kubectl delete -f k8s/frontend-service-deployment-improved.yaml
kubectl delete -f k8s/api-gateway-deployment-improved.yaml
kubectl delete -f k8s/order-service-deployment-improved.yaml
kubectl delete -f k8s/auth-service-deployment-improved.yaml
kubectl delete -f k8s/eureka-server-deployment-improved.yaml
kubectl delete -f k8s/redis-deployment-improved.yaml
kubectl delete -f k8s/mysql-deployment-improved.yaml

# Or delete everything at once
kubectl delete all --all

# Delete the cluster
kind delete cluster --name microservices-cluster
```

---

## Architecture Diagram 🏗️

```
┌─────────────────────────────────────────────────────┐
│            Kubernetes Cluster (Kind)                 │
│                                                      │
│  ┌────────────────────────────────────────────┐    │
│  │          Persistent Storage (PVC)          │    │
│  │                                            │    │
│  │  ┌──────────────┐    ┌──────────────┐    │    │
│  │  │    MySQL     │    │    Redis     │    │    │
│  │  │ (Stateful)   │    │ (Stateful)   │    │    │
│  │  │ Health Check │    │ Health Check │    │    │
│  │  └──────┬───────┘    └──────┬───────┘    │    │
│  └─────────┼──────────────────┼──────────────┘    │
│            │                  │                    │
│  ┌─────────┴──────────────────┴─────────────┐     │
│  │        Service Discovery Layer            │     │
│  │                                           │     │
│  │  ┌──────────────────────────────────┐    │     │
│  │  │      Eureka Server               │    │     │
│  │  │  Init: None                      │    │     │
│  │  │  Health Check: /actuator/health  │    │     │
│  │  └──────────────┬───────────────────┘    │     │
│  └─────────────────┼────────────────────────┘     │
│                    │                               │
│  ┌─────────────────┴────────────────────────┐     │
│  │       Business Services Layer            │     │
│  │                                          │     │
│  │  ┌─────────────┐    ┌─────────────┐    │     │
│  │  │Auth Service │    │Order Service│    │     │
│  │  │Init:        │    │Init:        │    │     │
│  │  │- MySQL      │    │- MySQL      │    │     │
│  │  │- Eureka     │    │- Eureka     │    │     │
│  │  │Health Checks│    │Health Checks│    │     │
│  │  └──────┬──────┘    └──────┬──────┘    │     │
│  └─────────┼──────────────────┼───────────┘     │
│            │                  │                   │
│  ┌─────────┴──────────────────┴───────────┐     │
│  │          Gateway Layer                  │     │
│  │                                         │     │
│  │  ┌──────────────────────────────┐      │     │
│  │  │      API Gateway             │      │     │
│  │  │  Init: Eureka                │      │     │
│  │  │  Routes to all services      │      │     │
│  │  │  NodePort: 30080             │      │     │
│  │  └──────────────┬───────────────┘      │     │
│  └─────────────────┼──────────────────────┘     │
│                    │                             │
│  ┌─────────────────┴──────────────────────┐     │
│  │        Frontend Layer                  │     │
│  │                                        │     │
│  │  ┌──────────────────────────────┐     │     │
│  │  │   Frontend Service (React)   │     │     │
│  │  │  Init: API Gateway           │     │     │
│  │  │  NodePort: 30090             │     │     │
│  │  └──────────────────────────────┘     │     │
│  └────────────────────────────────────────┘     │
└──────────────────────────────────────────────────┘
```

---

## Summary ✨

**What You Get:**
- ✅ Services start in the correct order automatically
- ✅ No more CrashLoopBackOff due to missing dependencies
- ✅ Kubernetes knows when services are actually ready
- ✅ Automatic health monitoring and restart
- ✅ Proper initialization timing
- ✅ Production-ready deployment setup

**Just run:**
```bash
./deploy-k8s-improved.sh
```

**And wait 15-20 minutes for everything to be ready!** 🚀

