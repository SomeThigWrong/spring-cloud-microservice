#!/bin/bash

# Deploy Monitoring and Observability Stack for Spring Cloud Microservices
# This script deploys Zipkin, ELK stack, Prometheus, and Grafana

set -e

echo "🚀 Starting deployment of monitoring and observability stack..."

# Check if kubectl is available
if ! command -v kubectl &> /dev/null; then
    echo "❌ kubectl is not installed or not in PATH"
    exit 1
fi

# Check if kind is available
if ! command -v kind &> /dev/null; then
    echo "❌ kind is not installed or not in PATH"
    exit 1
fi

# Get the current context
CURRENT_CONTEXT=$(kubectl config current-context)
echo "📋 Current Kubernetes context: $CURRENT_CONTEXT"

# Create namespace for monitoring
echo "📦 Creating monitoring namespace..."
kubectl create namespace monitoring --dry-run=client -o yaml | kubectl apply -f -

# Deploy Elasticsearch first (required by other components)
echo "🔍 Deploying Elasticsearch..."
kubectl apply -f k8s/elasticsearch-deployment.yaml

# Wait for Elasticsearch to be ready
echo "⏳ Waiting for Elasticsearch to be ready..."
kubectl wait --for=condition=available --timeout=300s deployment/elasticsearch -n default

# Deploy Zipkin
echo "🔍 Deploying Zipkin..."
kubectl apply -f k8s/zipkin-deployment.yaml

# Deploy Kibana
echo "📊 Deploying Kibana..."
kubectl apply -f k8s/kibana-deployment.yaml

# Deploy Fluentd for log collection
echo "📝 Deploying Fluentd..."
kubectl apply -f k8s/fluentd-deployment.yaml

# Deploy Prometheus
echo "📈 Deploying Prometheus..."
kubectl apply -f k8s/prometheus-deployment.yaml

# Deploy Grafana
echo "📊 Deploying Grafana..."
kubectl apply -f k8s/grafana-deployment.yaml

# Update existing services with monitoring configurations
echo "🔄 Updating existing services with monitoring configurations..."
kubectl apply -f k8s/eureka-server-deployment-improved.yaml
kubectl apply -f k8s/auth-service-deployment-improved.yaml
kubectl apply -f k8s/api-gateway-deployment-improved.yaml

# Wait for all deployments to be ready
echo "⏳ Waiting for all deployments to be ready..."

# Wait for monitoring stack
kubectl wait --for=condition=available --timeout=300s deployment/zipkin -n default
kubectl wait --for=condition=available --timeout=300s deployment/kibana -n default
kubectl wait --for=condition=available --timeout=300s deployment/prometheus -n default
kubectl wait --for=condition=available --timeout=300s deployment/grafana -n default

# Wait for updated services
kubectl wait --for=condition=available --timeout=300s deployment/eureka-server -n default
kubectl wait --for=condition=available --timeout=300s deployment/auth-service -n default
kubectl wait --for=condition=available --timeout=300s deployment/api-gateway -n default

echo "✅ All deployments are ready!"

# Display service information
echo ""
echo "🎉 Monitoring and Observability Stack Deployed Successfully!"
echo ""
echo "📋 Service Endpoints:"
echo "===================="

# Get node IP for external access
NODE_IP=$(kubectl get nodes -o jsonpath='{.items[0].status.addresses[?(@.type=="InternalIP")].address}')

echo "🔍 Zipkin (Distributed Tracing):"
echo "   URL: http://$NODE_IP:30411"
echo ""

echo "📊 Kibana (Log Visualization):"
echo "   URL: http://$NODE_IP:30561"
echo ""

echo "📈 Prometheus (Metrics Collection):"
echo "   URL: http://$NODE_IP:30091"
echo ""

echo "📊 Grafana (Monitoring Dashboards):"
echo "   URL: http://$NODE_IP:30300"
echo "   Username: admin"
echo "   Password: admin"
echo ""

echo "🔍 Elasticsearch (Log Storage):"
echo "   URL: http://$NODE_IP:30200"
echo ""

echo "🌐 API Gateway:"
echo "   URL: http://$NODE_IP:30080"
echo ""

echo "📝 Logging Configuration:"
echo "======================="
echo "• All microservices now include Spring Cloud Sleuth for distributed tracing"
echo "• Logs are automatically collected by Fluentd and sent to Elasticsearch"
echo "• Traces are sent to Zipkin for visualization"
echo "• Metrics are exposed via Prometheus endpoints"
echo "• Grafana dashboards are pre-configured for monitoring"
echo ""

echo "🔧 Next Steps:"
echo "=============="
echo "1. Access Grafana at http://$NODE_IP:30300 (admin/admin)"
echo "2. Access Zipkin at http://$NODE_IP:30411 to view distributed traces"
echo "3. Access Kibana at http://$NODE_IP:30561 to search and analyze logs"
echo "4. Access Prometheus at http://$NODE_IP:30090 to view metrics"
echo "5. Test your microservices to generate traces and logs"
echo ""

echo "📚 Useful Commands:"
echo "==================="
echo "• View all pods: kubectl get pods"
echo "• View all services: kubectl get services"
echo "• View logs: kubectl logs -f deployment/<service-name>"
echo "• Port forward: kubectl port-forward service/<service-name> <local-port>:<service-port>"
echo ""

echo "🎯 Monitoring Features Enabled:"
echo "==============================="
echo "✅ Spring Cloud Sleuth for distributed tracing"
echo "✅ Zipkin for trace visualization"
echo "✅ ELK stack for centralized logging"
echo "✅ Prometheus for metrics collection"
echo "✅ Grafana for monitoring dashboards"
echo "✅ Health checks and readiness probes"
echo "✅ Resource limits and requests"
echo ""

echo "🚀 Your microservices monitoring stack is ready!"
