#!/bin/bash

# Test All Services Script
# Run this after port forwarding to verify all services are accessible

echo "🧪 Testing all forwarded services..."
echo ""

# Test Frontend
echo "1️⃣  Testing Frontend (8090)..."
if curl -s http://localhost:8090/actuator/health > /dev/null 2>&1; then
    echo "   ✅ Frontend is accessible"
else
    echo "   ❌ Frontend is NOT accessible"
fi

# Test API Gateway
echo "2️⃣  Testing API Gateway (8080)..."
if curl -s http://localhost:8080/actuator/health > /dev/null 2>&1; then
    echo "   ✅ API Gateway is accessible"
else
    echo "   ❌ API Gateway is NOT accessible"
fi

# Test Eureka
echo "3️⃣  Testing Eureka (8761)..."
if curl -s http://localhost:8761/actuator/health > /dev/null 2>&1; then
    echo "   ✅ Eureka is accessible"
else
    echo "   ❌ Eureka is NOT accessible"
fi

# Test Auth Service
echo "4️⃣  Testing Auth Service (8082)..."
if curl -s http://localhost:8082/actuator/health > /dev/null 2>&1; then
    echo "   ✅ Auth Service is accessible"
else
    echo "   ❌ Auth Service is NOT accessible"
fi

# Test Order Service
echo "5️⃣  Testing Order Service (8081)..."
if curl -s http://localhost:8081/actuator/health > /dev/null 2>&1; then
    echo "   ✅ Order Service is accessible"
else
    echo "   ❌ Order Service is NOT accessible"
fi

echo ""
echo "🎉 Testing complete!"
echo ""
echo "🌐 Open these URLs in your browser:"
echo "   Main App:  http://localhost:8090"
echo "   API:       http://localhost:8080"
echo "   Dashboard: http://localhost:8761"

