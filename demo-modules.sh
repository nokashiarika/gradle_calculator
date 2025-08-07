#!/bin/bash

# Demo script for Deprecated Calculator Modules
echo "🧮 DEPRECATED CALCULATOR MODULES DEMO"
echo "======================================"
echo ""

echo "This demo shows how to use addition and subtraction through Gradle modules:"
echo ""

echo "1️⃣  Simple Addition (10 + 5):"
./add.sh 10 5
echo ""

echo "2️⃣  Simple Subtraction (25 - 8):"
./subtract.sh 25 8
echo ""

echo "3️⃣  Decimal Addition (15.75 + 4.25):"
./add.sh 15.75 4.25
echo ""

echo "4️⃣  Decimal Subtraction (100.5 - 25.3):"
./subtract.sh 100.5 25.3
echo ""

echo "5️⃣  Direct Gradle Tasks:"
echo "   Addition using Gradle task:"
./gradlew :addition-module:add -Pa=99 -Pb=1 -q
echo ""

echo "   Subtraction using Gradle task:"
./gradlew :subtraction-module:subtract -Pa=50 -Pb=13 -q
echo ""

echo "✅ Module Demo Complete!"
echo ""
echo "📚 Available Commands:"
echo "   ./add.sh <num1> <num2>           - Addition using shell script"
echo "   ./subtract.sh <num1> <num2>      - Subtraction using shell script"
echo "   ./gradlew :addition-module:add -Pa=<num1> -Pb=<num2>     - Direct Gradle addition"
echo "   ./gradlew :subtraction-module:subtract -Pa=<num1> -Pb=<num2> - Direct Gradle subtraction"
echo ""
echo "🏗️  Module Architecture:"
echo "   📁 addition-module/    - Independent addition logic"
echo "   📁 subtraction-module/ - Independent subtraction logic"  
echo "   📁 calculator-core/    - Web API that uses both modules"
echo "   📁 tests/             - Tests for all modules"
echo ""
echo "🚨 All modules use DEPRECATED Java 8 + Spring Boot 2.3.12 patterns!"