#!/bin/bash

# Setup script for Java 8 environment
# Run this once to add to your shell profile

echo "Setting up Java 8 environment for deprecated projects..."

# Add to .zshrc (since you're using zsh)
if ! grep -q "JAVA_HOME.*temurin-8" ~/.zshrc; then
    echo "" >> ~/.zshrc
    echo "# Java 8 for deprecated projects" >> ~/.zshrc
    echo "export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home" >> ~/.zshrc
    echo "" >> ~/.zshrc
    
    echo "✅ Added Java 8 to your ~/.zshrc"
    echo "🔄 Run 'source ~/.zshrc' or restart your terminal to apply changes"
else
    echo "ℹ️  Java 8 environment already configured in ~/.zshrc"
fi

echo ""
echo "Current Java version:"
/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home/bin/java -version

echo ""
echo "📦 This project uses Gradle wrapper (./gradlew) - no global Gradle installation needed!"
echo "🔧 Gradle version via wrapper:"
./gradlew --version | grep "Gradle " | head -1