#!/bin/bash

# Simple monitoring script to show current service metrics
# This script shows what data IS available from your services

echo "🔍 Microservices Monitoring Dashboard"
echo "===================================="
echo ""

# Function to get metrics from a service
get_service_metrics() {
    local service_name=$1
    local service_url=$2
    
    echo "📊 $service_name Metrics:"
    echo "------------------------"
    
    # Check if service is accessible
    if curl -s --connect-timeout 5 "$service_url/actuator/health" > /dev/null 2>&1; then
        echo "✅ Service is UP"
        
        # Get HTTP request metrics
        echo "📈 HTTP Request Statistics:"
        curl -s "$service_url/actuator/metrics/http.server.requests" 2>/dev/null | jq -r '
            "  • Total Requests: " + (.measurements[] | select(.statistic == "COUNT") | .value | tostring),
            "  • Total Time: " + (.measurements[] | select(.statistic == "TOTAL_TIME") | .value | tostring) + " seconds",
            "  • Max Response Time: " + (.measurements[] | select(.statistic == "MAX") | .value | tostring) + " seconds"
        ' 2>/dev/null || echo "  • No HTTP metrics available"
        
        # Get JVM metrics
        echo "🖥️  JVM Statistics:"
        curl -s "$service_url/actuator/metrics/jvm.memory.used" 2>/dev/null | jq -r '
            "  • Memory Used: " + (.measurements[] | select(.statistic == "VALUE") | .value | tostring) + " bytes"
        ' 2>/dev/null || echo "  • No JVM metrics available"
        
        # Get process metrics
        echo "⚙️  Process Statistics:"
        curl -s "$service_url/actuator/metrics/process.uptime" 2>/dev/null | jq -r '
            "  • Uptime: " + (.measurements[] | select(.statistic == "VALUE") | .value | tostring) + " seconds"
        ' 2>/dev/null || echo "  • No process metrics available"
        
    else
        echo "❌ Service is DOWN or not accessible"
    fi
    echo ""
}

# Check if jq is available
if ! command -v jq &> /dev/null; then
    echo "❌ jq is not installed. Please install jq to see formatted output."
    echo "   On macOS: brew install jq"
    echo "   On Ubuntu: sudo apt-get install jq"
    exit 1
fi

# Monitor each service
get_service_metrics "Order Service" "http://localhost:8081"
get_service_metrics "Auth Service" "http://localhost:8082"
get_service_metrics "API Gateway" "http://localhost:8080"

echo "🌐 Service Endpoints:"
echo "===================="
echo "• Order Service: http://localhost:8081"
echo "• Auth Service: http://localhost:8082" 
echo "• API Gateway: http://localhost:8080"
echo "• Frontend: http://localhost:8090"
echo ""

echo "📊 Monitoring Tools:"
echo "==================="
echo "• Grafana: http://localhost:30300 (admin/admin)"
echo "• Prometheus: http://localhost:30091"
echo "• Zipkin: http://localhost:30411"
echo "• Kibana: http://localhost:30561"
echo ""

echo "💡 To see real-time metrics, run this script periodically:"
echo "   watch -n 5 ./monitor-services.sh"




