#!/bin/bash

echo "🔗 Complex Multi-Module Dependency Analysis"
echo "==========================================="
echo ""

echo "📊 Module Dependency Tree:"
echo "=========================="
./gradlew dependencies --configuration compileClasspath | head -50

echo ""
echo "🎯 Calculator-Core Dependencies (Main Application):"
echo "=================================================="
./gradlew :calculator-core:dependencies --configuration compileClasspath

echo ""
echo "➕ Addition Module Dependencies:"
echo "==============================="
./gradlew :addition-module:dependencies --configuration compileClasspath

echo ""
echo "📊 Value Module (Foundation):"
echo "============================"
./gradlew :value-module:dependencies --configuration compileClasspath

echo ""
echo "✅ Validation Module Dependencies:"
echo "================================="
./gradlew :validation-module:dependencies --configuration compileClasspath