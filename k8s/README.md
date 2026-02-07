# Kubernetes Deployment Files

## Active Deployment Files (USE THESE)

These are the production-ready deployment files with proper health checks and startup ordering:

- ✅ `mysql-deployment-improved.yaml` - MySQL with health checks
- ✅ `redis-deployment-improved.yaml` - Redis with health checks
- ✅ `eureka-server-deployment-improved.yaml` - Service Discovery
- ✅ `auth-service-deployment-improved.yaml` - Authentication (waits for MySQL + Eureka)
- ✅ `order-service-deployment-improved.yaml` - Order Management (waits for MySQL + Eureka)
- ✅ `api-gateway-deployment-improved.yaml` - API Gateway (waits for Eureka)
- ✅ `frontend-service-deployment-improved.yaml` - React Frontend (waits for Gateway)

## How to Deploy

### Recommended: Use the automated script

```bash
# From project root
./deploy-k8s-improved.sh
```

This script:
- Deploys services in the correct order
- Waits for each service to be ready
- Handles health checks automatically
- Takes 15-20 minutes

### Manual Deployment

```bash
# 1. Infrastructure
kubectl apply -f mysql-deployment-improved.yaml
kubectl wait --for=condition=available deployment/mysql --timeout=180s

kubectl apply -f redis-deployment-improved.yaml
kubectl wait --for=condition=available deployment/redis --timeout=120s

# 2. Service Discovery
kubectl apply -f eureka-server-deployment-improved.yaml
kubectl wait --for=condition=available deployment/eureka-server --timeout=240s
sleep 30

# 3. Business Services
kubectl apply -f auth-service-deployment-improved.yaml
kubectl apply -f order-service-deployment-improved.yaml
kubectl wait --for=condition=available deployment/auth-service --timeout=300s
kubectl wait --for=condition=available deployment/order-service --timeout=300s

# 4. Gateway & Frontend
kubectl apply -f api-gateway-deployment-improved.yaml
kubectl wait --for=condition=available deployment/api-gateway --timeout=240s

kubectl apply -f frontend-service-deployment-improved.yaml
kubectl wait --for=condition=available deployment/frontend-service --timeout=180s
```

## Old Files

Old deployment files have been moved to `old-unused/` directory:
- These are the original files without health checks or startup ordering
- Kept for reference only
- **Do not use for deployment**

## Documentation

- **Complete Guide**: See `../K8S-STARTUP-GUIDE.md`
- **Quick Reference**: See `../K8S-QUICK-DEPLOY.md`
- **What's New**: See `../WHATS-NEW.md`

## Features

All improved deployments include:

### Init Containers
Services wait for dependencies before starting:
- Auth/Order services wait for MySQL + Eureka
- API Gateway waits for Eureka
- Frontend waits for API Gateway

### Health Checks
Three types of probes:
- **Startup Probe**: Gives up to 400s for service to start
- **Readiness Probe**: Controls traffic routing
- **Liveness Probe**: Monitors health and auto-restarts

### Resource Management
Proper CPU and memory limits:
```yaml
resources:
  requests:
    memory: "512Mi"
    cpu: "500m"
  limits:
    memory: "1Gi"
    cpu: "1000m"
```

## Access Services

After deployment:

```bash
# Port forward
kubectl port-forward svc/frontend-service 8090:8090
kubectl port-forward svc/api-gateway-service 8080:8080
kubectl port-forward svc/eureka-server-service 8761:8761

# Access
open http://localhost:8090  # Frontend
open http://localhost:8080  # API Gateway
open http://localhost:8761  # Eureka Dashboard
```

## Troubleshooting

```bash
# Check pod status
kubectl get pods

# Check logs
kubectl logs -l app=auth-service

# Check init container logs
kubectl logs <pod-name> -c wait-for-mysql

# Describe pod
kubectl describe pod <pod-name>
```

See `../K8S-STARTUP-GUIDE.md` for detailed troubleshooting.

