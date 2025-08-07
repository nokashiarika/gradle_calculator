#!/bin/bash

# Deprecated Calculator Application Startup Script
echo "🚨 Starting DEPRECATED Calculator Application 🚨"
echo "================================================"

# Set Java 8 environment
export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home

echo "Java Version: $(java -version 2>&1 | head -1)"
echo "Gradle Version: $(./gradlew --version | grep 'Gradle ' | head -1)"
echo "================================================"
echo ""
echo "Building application..."

# Build the application using wrapper (skip tests)
./gradlew :calculator-core:build -x test

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Build successful! Starting application..."
    echo "🌐 Application will be available at: http://localhost:8080"
    echo "🗄️  H2 Console: http://localhost:8080/h2-console"
    echo "❤️  Health Check: http://localhost:8080/api/calculator/health"
    echo ""
    echo "Press Ctrl+C to stop the application"
    echo "================================================"
    
    # Run the application using wrapper
    ./gradlew :calculator-core:bootRun
else
    echo "❌ Build failed!"
    exit 1
fi