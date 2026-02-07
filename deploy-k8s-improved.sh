#!/bin/bash

# Kubernetes Deployment Script with Proper Startup Order
# This script deploys services in the correct order and waits for each to be ready

set -e

echo "======================================"
echo "  Microservices K8s Deployment"
echo "  With Proper Startup Ordering"
echo "======================================"
echo ""

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Function to wait for deployment to be ready
wait_for_deployment() {
    local deployment_name=$1
    local timeout=${2:-300}
    
    echo -e "${YELLOW}⏳ Waiting for $deployment_name to be ready...${NC}"
    
    if kubectl wait --for=condition=available --timeout=${timeout}s deployment/$deployment_name 2>/dev/null; then
        echo -e "${GREEN}✅ $deployment_name is ready!${NC}"
        return 0
    else
        echo -e "${RED}❌ $deployment_name failed to become ready within ${timeout}s${NC}"
        echo "Checking pod status..."
        kubectl get pods -l app=$deployment_name
        echo "Checking pod logs..."
        kubectl logs -l app=$deployment_name --tail=50 || true
        return 1
    fi
}

# Function to wait for pod to be ready
wait_for_pod() {
    local app_label=$1
    local timeout=${2:-300}
    
    echo -e "${YELLOW}⏳ Waiting for $app_label pod to be ready...${NC}"
    
    if kubectl wait --for=condition=ready --timeout=${timeout}s pod -l app=$app_label 2>/dev/null; then
        echo -e "${GREEN}✅ $app_label pod is ready!${NC}"
        return 0
    else
        echo -e "${RED}❌ $app_label pod failed to become ready${NC}"
        return 1
    fi
}

echo "================================================"
echo "STEP 1: Deploy Infrastructure Services"
echo "================================================"
echo ""

# Deploy MySQL
echo "📦 Deploying MySQL..."
kubectl apply -f k8s/mysql-deployment-improved.yaml
wait_for_deployment mysql 180
wait_for_pod mysql 180
sleep 10
echo ""

# Deploy Redis
echo "📦 Deploying Redis..."
kubectl apply -f k8s/redis-deployment-improved.yaml
wait_for_deployment redis 120
wait_for_pod redis 120
sleep 5
echo ""

echo "================================================"
echo "STEP 2: Deploy Core Services"
echo "================================================"
echo ""

# Deploy Eureka Server (Service Discovery)
echo "🔍 Deploying Eureka Server..."
kubectl apply -f k8s/eureka-server-deployment-improved.yaml
wait_for_deployment eureka-server 240
wait_for_pod eureka-server 240
echo "⏳ Giving Eureka time to fully start..."
sleep 30
echo ""

echo "================================================"
echo "STEP 3: Deploy Business Services"
echo "================================================"
echo ""

# Deploy Auth Service
echo "🔐 Deploying Auth Service..."
kubectl apply -f k8s/auth-service-deployment-improved.yaml
wait_for_deployment auth-service 300
wait_for_pod auth-service 300
sleep 10
echo ""

# Deploy Order Service
echo "📦 Deploying Order Service..."
kubectl apply -f k8s/order-service-deployment-improved.yaml
wait_for_deployment order-service 300
wait_for_pod order-service 300
sleep 10
echo ""

echo "================================================"
echo "STEP 4: Deploy Gateway & Frontend"
echo "================================================"
echo ""

# Deploy API Gateway
echo "🌐 Deploying API Gateway..."
kubectl apply -f k8s/api-gateway-deployment-improved.yaml
wait_for_deployment api-gateway 240
wait_for_pod api-gateway 240
sleep 15
echo ""

# Deploy Frontend
echo "🎨 Deploying Frontend Service..."
kubectl apply -f k8s/frontend-service-deployment-improved.yaml
wait_for_deployment frontend-service 180
wait_for_pod frontend-service 180
echo ""

echo "================================================"
echo "DEPLOYMENT COMPLETE! 🎉"
echo "================================================"
echo ""

# Display deployment status
echo "📊 Deployment Status:"
echo "--------------------"
kubectl get deployments
echo ""

echo "🌐 Services:"
echo "------------"
kubectl get services
echo ""

echo "📦 Pods:"
echo "--------"
kubectl get pods
echo ""

echo "================================================"
echo "ACCESS INFORMATION"
echo "================================================"
echo ""

# Get node IP (for kind/minikube)
if command -v kubectl &> /dev/null; then
    NODE_IP=$(kubectl get nodes -o jsonpath='{.items[0].status.addresses[?(@.type=="InternalIP")].address}')
    
    echo "🌐 Access URLs:"
    echo "  Frontend:       http://$NODE_IP:30090"
    echo "  API Gateway:    http://$NODE_IP:30080"
    echo "  Eureka Dashboard: Port forward required"
    echo ""
    echo "📝 Port Forward Commands (if needed):"
    echo "  kubectl port-forward svc/eureka-server-service 8761:8761"
    echo "  kubectl port-forward svc/api-gateway-service 8080:8080"
    echo "  kubectl port-forward svc/frontend-service 8090:8090"
    echo ""
fi

echo "================================================"
echo "MONITORING COMMANDS"
echo "================================================"
echo ""
echo "🔍 View all resources:"
echo "  kubectl get all"
echo ""
echo "📋 View logs:"
echo "  kubectl logs -l app=auth-service -f"
echo "  kubectl logs -l app=order-service -f"
echo ""
echo "🔄 Check pod status:"
echo "  kubectl get pods -w"
echo ""
echo "🛠️  Describe pod (for troubleshooting):"
echo "  kubectl describe pod <pod-name>"
echo ""

echo "✨ Deployment completed successfully!"

