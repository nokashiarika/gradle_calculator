#!/bin/bash

# Test script for the deprecated calculator API
echo "🧪 Testing Deprecated Calculator API"
echo "====================================="

# Check if app is running
if ! curl -s http://localhost:8080/api/calculator/health > /dev/null; then
    echo "❌ Application is not running!"
    echo "💡 Start it with: ./run-app.sh"
    exit 1
fi

echo "✅ Application is running!"
echo ""

# Test health endpoint
echo "🏥 Testing health endpoint..."
curl -s http://localhost:8080/api/calculator/health | jq '.' 2>/dev/null || curl -s http://localhost:8080/api/calculator/health
echo -e "\n"

# Test deprecated addition endpoint
echo "➕ Testing deprecated addition (10 + 5)..."
curl -s "http://localhost:8080/api/calculator/add?a=10&b=5" | jq '.' 2>/dev/null || curl -s "http://localhost:8080/api/calculator/add?a=10&b=5"
echo -e "\n"

# Test modern addition endpoint
echo "➕ Testing modern addition (25.5 + 14.3)..."
curl -s -X POST http://localhost:8080/api/calculator/calculate \
  -H "Content-Type: application/json" \
  -d '{"firstOperand":25.5,"secondOperand":14.3,"operation":"addition"}' | jq '.' 2>/dev/null || curl -s -X POST http://localhost:8080/api/calculator/calculate -H "Content-Type: application/json" -d '{"firstOperand":25.5,"secondOperand":14.3,"operation":"addition"}'
echo -e "\n"

# Test subtraction endpoint
echo "➖ Testing subtraction (100 - 25)..."
curl -s -X POST http://localhost:8080/api/calculator/calculate \
  -H "Content-Type: application/json" \
  -d '{"firstOperand":100,"secondOperand":25,"operation":"subtraction"}' | jq '.' 2>/dev/null || curl -s -X POST http://localhost:8080/api/calculator/calculate -H "Content-Type: application/json" -d '{"firstOperand":100,"secondOperand":25,"operation":"subtraction"}'
echo -e "\n"

# Test calculation history
echo "📚 Testing calculation history..."
curl -s "http://localhost:8080/api/calculator/history?limit=5" | jq '.' 2>/dev/null || curl -s "http://localhost:8080/api/calculator/history?limit=5"
echo -e "\n"

echo "🎉 API testing completed!"
echo "🗄️  Check H2 Console at: http://localhost:8080/h2-console"
echo "    JDBC URL: jdbc:h2:mem:calculatordb"
echo "    Username: sa"
echo "    Password: (empty)"