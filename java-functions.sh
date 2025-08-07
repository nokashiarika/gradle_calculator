#!/bin/bash

# Java Version Management Functions
# Add this to your ~/.zshrc for permanent access:
# source /path/to/this/file

# Function to switch to Java 8
java8() {
    export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home
    export PATH=$JAVA_HOME/bin:$PATH
    echo "✅ Switched to Java 8"
    java -version
}

# Function to switch to Java 17
java17() {
    export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home
    export PATH=$JAVA_HOME/bin:$PATH
    echo "✅ Switched to Java 17"
    java -version
}

# Function to list Java versions
javalist() {
    echo "📋 Available Java Versions:"
    /usr/libexec/java_home -V 2>&1 | grep -E "^\s+[0-9]"
    echo ""
    echo "💡 Current Java Version:"
    java -version 2>&1 | head -1
    echo ""
    echo "🔧 Current JAVA_HOME: ${JAVA_HOME:-'Not set'}"
}

# Function to get Java home for a specific version
javahome() {
    if [ -z "$1" ]; then
        echo "Usage: javahome <version>"
        echo "Example: javahome 8"
        echo "Example: javahome 17"
        return 1
    fi
    
    case "$1" in
        "8")
            echo "/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home"
            ;;
        "17")
            echo "/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home"
            ;;
        *)
            echo "❌ Unsupported Java version: $1"
            echo "Available versions: 8, 17"
            return 1
            ;;
    esac
}

echo "☕ Java Management Functions Loaded!"
echo "Commands:"
echo "  java8      - Switch to Java 8"
echo "  java17     - Switch to Java 17"  
echo "  javalist   - List available versions"
echo "  javahome   - Get JAVA_HOME for a version"