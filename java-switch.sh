#!/bin/bash

# Java Version Switcher
# Usage: ./java-switch.sh [8|17|list]

case "$1" in
    "8")
        export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home
        echo "✅ Switched to Java 8"
        echo "JAVA_HOME=$JAVA_HOME"
        java -version
        ;;
    "17")
        export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home
        echo "✅ Switched to Java 17"
        echo "JAVA_HOME=$JAVA_HOME"
        java -version
        ;;
    "list"|"ls"|"-l")
        echo "📋 Available Java Versions:"
        /usr/libexec/java_home -V 2>&1 | grep -E "^\s+[0-9]"
        echo ""
        echo "💡 Current Java Version:"
        java -version 2>&1 | head -1
        echo ""
        echo "🔧 Current JAVA_HOME: ${JAVA_HOME:-'Not set'}"
        ;;
    *)
        echo "☕ Java Version Switcher"
        echo "======================="
        echo "Usage: $0 [8|17|list]"
        echo ""
        echo "Commands:"
        echo "  $0 8      - Switch to Java 8"
        echo "  $0 17     - Switch to Java 17"
        echo "  $0 list   - List available Java versions"
        echo ""
        echo "📋 Available Java Versions:"
        /usr/libexec/java_home -V 2>&1 | grep -E "^\s+[0-9]"
        echo ""
        echo "💡 Current: $(java -version 2>&1 | head -1)"
        ;;
esac