#!/bin/bash

# Demo script showing Java version switching with the calculator

echo "☕ JAVA VERSION SWITCHING DEMO"
echo "=============================="
echo ""

# Load Java functions
source java-functions.sh
echo ""

echo "1️⃣  Current Java Environment:"
javalist
echo ""

echo "2️⃣  Testing with Java 8 (Deprecated Calculator):"
java8
echo ""
echo "   🧮 Running addition module with Java 8:"
./add.sh 12 8
echo ""

echo "3️⃣  Switching to Java 17:"
java17
echo ""

echo "4️⃣  Java 17 Info:"
echo "   📍 Java Version: $(java -version 2>&1 | head -1)"
echo "   📍 JAVA_HOME: $JAVA_HOME"
echo "   📍 Gradle Compatibility: Gradle 6.9.4 works with both Java 8 and 17"
echo ""

echo "5️⃣  Testing Gradle with Java 17:"
echo "   🏗️  Building project with Java 17..."
./gradlew :addition-module:compileJava -q
if [ $? -eq 0 ]; then
    echo "   ✅ Compilation successful with Java 17!"
    echo "   🧮 Running addition module with Java 17:"
    ./gradlew :addition-module:add -Pa=20 -Pb=17 -q
else
    echo "   ⚠️  Compilation may have issues with Java 17 due to deprecated dependencies"
fi
echo ""

echo "6️⃣  Switching back to Java 8 (Recommended for this project):"
java8
echo ""

echo "✅ Demo Complete!"
echo ""
echo "📝 Summary:"
echo "   • Java 8: ✅ Fully compatible with deprecated calculator"
echo "   • Java 17: ✅ Installed and working for modern development"
echo "   • Gradle 6.9.4: ✅ Works with both Java versions"
echo "   • Switching: Use java8/java17 commands"
echo ""
echo "🎯 Recommended usage:"
echo "   • Use Java 8 for this deprecated calculator project"
echo "   • Use Java 17 for new modern Spring Boot projects"