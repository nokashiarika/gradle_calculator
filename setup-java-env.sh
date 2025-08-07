#!/bin/bash

# Setup script for Java environment management
# Run this once to add to your shell profile

echo "Setting up Java environment for both legacy and modern development..."

# Add Java functions to .zshrc (since you're using zsh)
if ! grep -q "Java Management Functions" ~/.zshrc; then
    echo "" >> ~/.zshrc
    echo "# Java Management Functions" >> ~/.zshrc
    echo "source \"$(pwd)/java-functions.sh\"" >> ~/.zshrc
    echo "" >> ~/.zshrc
    
    echo "✅ Added Java management functions to your ~/.zshrc"
    echo "🔄 Run 'source ~/.zshrc' or restart your terminal to apply changes"
else
    echo "ℹ️  Java environment already configured in ~/.zshrc"
fi

echo ""
echo "📋 Available Java Versions:"
/usr/libexec/java_home -V 2>&1 | grep -E "^\s+[0-9]"

echo ""
echo "💡 Current Java Version:"
java -version 2>&1 | head -1

echo ""
echo "🔧 Current JAVA_HOME: ${JAVA_HOME:-'Not set'}"

echo ""
echo "📦 This project uses Gradle wrapper (./gradlew) - no global Gradle installation needed!"
echo "🔧 Gradle version via wrapper:"
./gradlew --version | grep "Gradle " | head -1

echo ""
echo "🎯 Usage:"
echo "  java8      - Switch to Java 8 (for this deprecated project)"
echo "  java17     - Switch to Java 17 (for modern development)"
echo "  javalist   - List available Java versions"
echo "  ./java-switch.sh [8|17|list] - Alternative switching method"