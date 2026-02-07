# Port Forwarding Guide - Access All Services 🚀

## Method 1: Automated Script (Easiest!) ⭐

I've created a convenient script that forwards all ports at once.

### Run the Script:

```bash
./port-forward-all.sh
```

This will forward all services and you can access them at:
- **Frontend UI**: http://localhost:8090
- **API Gateway**: http://localhost:8080
- **Eureka Dashboard**: http://localhost:8761
- **Auth Service**: http://localhost:8082
- **Order Service**: http://localhost:8081

**To stop**: Press `Ctrl+C`

---

## Method 2: Individual Terminal Windows

Open **5 separate terminal windows** and run one command in each:

### Terminal 1 - Frontend (Main UI):
```bash
kubectl port-forward svc/frontend-service 8090:8090
```

### Terminal 2 - API Gateway (Main Entry Point):
```bash
kubectl port-forward svc/api-gateway-service 8080:8080
```

### Terminal 3 - Eureka (Service Registry):
```bash
kubectl port-forward svc/eureka-server-service 8761:8761
```

### Terminal 4 - Auth Service:
```bash
kubectl port-forward svc/auth-service 8082:8082
```

### Terminal 5 - Order Service:
```bash
kubectl port-forward svc/order-service 8081:8081
```

---

## Method 3: Background Processes

Run all port forwards in the background:

```bash
# Forward all services
kubectl port-forward svc/frontend-service 8090:8090 &
kubectl port-forward svc/api-gateway-service 8080:8080 &
kubectl port-forward svc/eureka-server-service 8761:8761 &
kubectl port-forward svc/auth-service 8082:8082 &
kubectl port-forward svc/order-service 8081:8081 &

echo "All services forwarded! Check with: jobs"
```

**To stop all:**
```bash
# Kill all background kubectl processes
killall kubectl
# Or
kill $(jobs -p)
```

---

## Method 4: Using tmux (Advanced)

If you have tmux installed:

```bash
# Create new session
tmux new-session -d -s k8s-forward

# Split into panes and forward services
tmux send-keys -t k8s-forward "kubectl port-forward svc/frontend-service 8090:8090" C-m
tmux split-window -t k8s-forward -h
tmux send-keys -t k8s-forward "kubectl port-forward svc/api-gateway-service 8080:8080" C-m
tmux split-window -t k8s-forward -v
tmux send-keys -t k8s-forward "kubectl port-forward svc/eureka-server-service 8761:8761" C-m

# Attach to session
tmux attach -t k8s-forward
```

**To detach**: Press `Ctrl+B` then `D`

**To kill session**:
```bash
tmux kill-session -t k8s-forward
```

---

## Quick Reference - All Service URLs

Once port forwarding is active:

| Service | URL | Description |
|---------|-----|-------------|
| **Frontend** | http://localhost:8090 | Main Web UI - Start here! |
| **API Gateway** | http://localhost:8080 | Routes to all services |
| **Eureka** | http://localhost:8761 | Service registry dashboard |
| **Auth Service** | http://localhost:8082 | Authentication API |
| **Order Service** | http://localhost:8081 | Orders API |

### Health Check URLs

```bash
# Check all services are healthy
curl http://localhost:8090/actuator/health  # Frontend
curl http://localhost:8080/actuator/health  # API Gateway
curl http://localhost:8082/actuator/health  # Auth
curl http://localhost:8081/actuator/health  # Orders
```

---

## Troubleshooting

### Port Already in Use?

If you get "address already in use" error:

```bash
# Find what's using the port (e.g., 8080)
lsof -ti:8080

# Kill the process
kill -9 $(lsof -ti:8080)

# Or use different local port
kubectl port-forward svc/api-gateway-service 8081:8080
# Now access at http://localhost:8081 instead
```

### Check Running Port Forwards

```bash
# List all kubectl port-forward processes
ps aux | grep "kubectl port-forward"

# Or if using background jobs
jobs -l
```

### Stop All Port Forwards

```bash
# Method 1: Kill all kubectl processes
killall kubectl

# Method 2: Kill background jobs
kill $(jobs -p)

# Method 3: Kill specific PIDs
ps aux | grep "kubectl port-forward" | grep -v grep | awk '{print $2}' | xargs kill
```

---

## Recommended Setup for Daily Use

### Option A: Just the Essentials (2 forwards)

Most common setup - only forward what you need:

**Terminal 1:**
```bash
kubectl port-forward svc/frontend-service 8090:8090
```

**Terminal 2:**
```bash
kubectl port-forward svc/api-gateway-service 8080:8080
```

Access everything through the frontend at http://localhost:8090

---

### Option B: Full Access (Use the script!)

```bash
./port-forward-all.sh
```

Then access:
- Main App: http://localhost:8090
- API: http://localhost:8080
- Monitoring: http://localhost:8761

---

## Pro Tips 💡

1. **Use the API Gateway** (port 8080) as your main API endpoint - it routes to all services

2. **Check Eureka Dashboard** (port 8761) to verify all services are registered

3. **Frontend** (port 8090) is your main user interface

4. **Keep port-forward terminals visible** - if they crash, your access stops

5. **Use the automated script** for the easiest setup!

---

## Quick Start Commands

```bash
# Start all port forwards
./port-forward-all.sh

# In another terminal, verify all services
curl -s http://localhost:8090/actuator/health | grep UP
curl -s http://localhost:8080/actuator/health | grep UP
curl -s http://localhost:8761/actuator/health | grep UP

# Open the main app
open http://localhost:8090
# or on Linux:
xdg-open http://localhost:8090
```

---

## Need Help?

```bash
# Check if pods are running
kubectl get pods

# Check services
kubectl get svc

# View pod logs
kubectl logs -f <pod-name>

# Restart a service
kubectl rollout restart deployment/<service-name>
```

---

**Ready to go! Run `./port-forward-all.sh` to access all your services! 🎉**

