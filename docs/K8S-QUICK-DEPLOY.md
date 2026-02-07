# ⚡ Quick K8s Deployment - TL;DR

## One Command Deployment 🚀

```bash
./deploy-k8s-improved.sh
```

That's it! Wait 15-20 minutes and everything will be ready.

---

## Manual Steps (If Needed)

### 1. Create Cluster
```bash
kind create cluster --name microservices-cluster
```

### 2. Build Images
```bash
mvn clean install -DskipTests
docker build -t eureka-server:latest ./eureka-server
docker build -t auth-service:latest ./auth-service
docker build -t order-service:latest ./order-service
docker build -t api-gateway:latest ./api-gateway
docker build -t frontend-service:latest ./frontend-service
```

### 3. Load to Kind
```bash
kind load docker-image eureka-server:latest --name microservices-cluster
kind load docker-image auth-service:latest --name microservices-cluster
kind load docker-image order-service:latest --name microservices-cluster
kind load docker-image api-gateway:latest --name microservices-cluster
kind load docker-image frontend-service:latest --name microservices-cluster
```

### 4. Deploy
```bash
./deploy-k8s-improved.sh
```

---

## Check Status

```bash
# Watch pods
kubectl get pods -w

# Check all
kubectl get all

# Check specific service
kubectl logs -l app=auth-service -f
```

---

## Access

```bash
# Port forward
kubectl port-forward svc/frontend-service 8090:8090
kubectl port-forward svc/api-gateway-service 8080:8080

# Open
open http://localhost:8090
```

---

## Troubleshoot

```bash
# Pod stuck?
kubectl describe pod <pod-name>

# Logs
kubectl logs <pod-name>
kubectl logs <pod-name> --previous

# Init container logs
kubectl logs <pod-name> -c wait-for-mysql
```

---

## Clean Up

```bash
kubectl delete all --all
kind delete cluster --name microservices-cluster
```

---

## What's Different?

✅ **Init Containers** - Wait for dependencies  
✅ **Health Checks** - Proper readiness detection  
✅ **Startup Order** - Script deploys in sequence  
✅ **Auto-waiting** - No manual intervention needed  

See **K8S-STARTUP-GUIDE.md** for details.

