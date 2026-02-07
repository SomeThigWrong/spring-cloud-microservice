#!/bin/bash

# Port Forward All Services Script
# This script forwards all microservice ports for easy access

echo "🚀 Starting port forwarding for all microservices..."
echo ""
echo "Services will be accessible at:"
echo "  - Frontend:       http://localhost:5000"
echo "  - API Gateway:    http://localhost:8080"
echo "  - Eureka:         http://localhost:8761"
echo "  - Auth Service:   http://localhost:8082"
echo "  - Order Service:  http://localhost:8081"
echo "  - Category Service: http://localhost:8086"
echo "  - Prometheus:     http://localhost:9090"
echo "  - Grafana:        http://localhost:3000"
echo "  - Kibana:         http://localhost:5601"
echo "  - Elasticsearch:  http://localhost:9200"
echo "  - Zipkin:         http://localhost:9411"
echo ""
echo "⚠️  Press Ctrl+C to stop all port forwards"
echo ""

# Function to cleanup on exit
cleanup() {
    echo ""
    echo "🛑 Stopping all port forwards..."
    kill $(jobs -p) 2>/dev/null
    echo "✅ All port forwards stopped"
    exit 0
}

# Trap Ctrl+C
trap cleanup SIGINT SIGTERM

# Forward all services in the background
echo "📡 Forwarding Frontend Service (5000)..."
kubectl port-forward svc/frontend-service 5000:80 > /dev/null 2>&1 &
sleep 2

echo "📡 Forwarding API Gateway (8080)..."
kubectl port-forward svc/api-gateway-service 8080:8080 > /dev/null 2>&1 &
sleep 2

echo "📡 Forwarding Eureka Server (8761)..."
kubectl port-forward svc/eureka-server-service 8761:8761 > /dev/null 2>&1 &
sleep 2

echo "📡 Forwarding Auth Service (8082)..."
kubectl port-forward svc/auth-service 8082:8082 > /dev/null 2>&1 &
sleep 2

echo "📡 Forwarding Order Service (8081)..."
kubectl port-forward svc/order-service 8081:8081 > /dev/null 2>&1 &
sleep 2

echo "📡 Forwarding Category Service (8086)..."
kubectl port-forward svc/category-service 8086:8086 > /dev/null 2>&1 &
sleep 2

echo "📡 Forwarding Prometheus (9090)..."
kubectl port-forward svc/prometheus-service 9090:9090 > /dev/null 2>&1 &
sleep 2

echo "📡 Forwarding Grafana (3000)..."
kubectl port-forward svc/grafana-service 3000:3000 > /dev/null 2>&1 &
sleep 2

echo "📡 Forwarding Kibana (5601)..."
kubectl port-forward svc/kibana-service 5601:5601 > /dev/null 2>&1 &
sleep 2

echo "📡 Forwarding Elasticsearch (9200)..."
kubectl port-forward svc/elasticsearch-service 9200:9200 > /dev/null 2>&1 &
sleep 2

echo "📡 Forwarding Zipkin (9411)..."
kubectl port-forward svc/zipkin-service 9411:9411 > /dev/null 2>&1 &
sleep 2

echo ""
echo "✅ All services are now forwarded!"
echo ""
echo "🌐 Access your services:"
echo "   Frontend UI:       http://localhost:5000"
echo "   API Gateway:       http://localhost:8080"
echo "   Eureka Dashboard:  http://localhost:8761"
echo "   Auth Service:      http://localhost:8082"
echo "   Order Service:     http://localhost:8081"
echo "   Category Service:  http://localhost:8086"
echo ""
echo "📊 Monitoring Services:"
echo "   Prometheus:      http://localhost:9090"
echo "   Grafana:         http://localhost:3000"
echo "   Kibana:          http://localhost:5601"
echo "   Elasticsearch:   http://localhost:9200"
echo "   Zipkin:          http://localhost:9411"
echo ""
echo "💡 Tip: Use API Gateway (port 8080) as your main entry point"
echo ""
echo "Press Ctrl+C to stop all port forwards..."
echo ""

# Wait forever
wait

