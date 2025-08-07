# Java Version Switching Guide

## ✅ **Installed Java Versions**

You now have both Java versions installed:
- **Java 8** (1.8.0_462) - For deprecated projects like this calculator
- **Java 17** (17.0.16) - For modern development

## 🔄 **How to Switch Java Versions**

### **Method 1: Shell Functions (Recommended)**
```bash
# Load the functions (run once per terminal session)
source java-functions.sh

# Switch to Java 8
java8

# Switch to Java 17
java17

# List available versions
javalist

# Get JAVA_HOME for a version
javahome 8    # Returns Java 8 path
javahome 17   # Returns Java 17 path
```

### **Method 2: Shell Script**
```bash
# Switch to Java 8
./java-switch.sh 8

# Switch to Java 17
./java-switch.sh 17

# List versions
./java-switch.sh list
```

### **Method 3: Manual Environment Variables**
```bash
# Switch to Java 8
export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-8.jdk/Contents/Home
export PATH=$JAVA_HOME/bin:$PATH

# Switch to Java 17
export JAVA_HOME=/Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home
export PATH=$JAVA_HOME/bin:$PATH
```

### **Method 4: Using java_home utility**
```bash
# Set Java 8
export JAVA_HOME=$(/usr/libexec/java_home -v 1.8)

# Set Java 17
export JAVA_HOME=$(/usr/libexec/java_home -v 17)
```

## 🎯 **Use Cases**

### **For This Deprecated Calculator Project**
```bash
java8                           # Switch to Java 8
./gradlew build                 # Build with Java 8
./run-app.sh                    # Run deprecated app
./add.sh 10 5                   # Use modules with Java 8
```

### **For Modern Development**
```bash
java17                          # Switch to Java 17
./gradlew build                 # Build with Java 17 (may fail due to deprecated dependencies)
# Create new modern projects with Java 17
```

## 🔧 **Permanent Setup**

### **Add to ~/.zshrc for permanent access:**
```bash
# Add this line to your ~/.zshrc
source /Users/nokash/Desktop/Simple\ Apps/GradleCalculator/java-functions.sh

# Or copy the functions directly to ~/.zshrc
```

### **Project-specific Java versions:**
```bash
# For this deprecated project, always use Java 8
cd /Users/nokash/Desktop/Simple\ Apps/GradleCalculator
java8

# For modern projects, use Java 17
cd /path/to/modern/project
java17
```

## 📊 **Current Status**

### **Verify Installation:**
```bash
# List all Java versions
/usr/libexec/java_home -V

# Check current version
java -version

# Check current JAVA_HOME
echo $JAVA_HOME
```

### **Expected Output:**
```
Matching Java Virtual Machines (2):
    17.0.16 (arm64) "Eclipse Adoptium" - "OpenJDK 17.0.16"
    1.8.0_462 (x86_64) "Eclipse Temurin" - "Eclipse Temurin 8"
```

## ⚠️ **Important Notes**

1. **Deprecated Calculator**: Always use **Java 8** for this project
2. **Modern Projects**: Use **Java 17** for new development
3. **Session Scope**: Java version switches only apply to the current terminal session
4. **Gradle Compatibility**: This project's Gradle 6.9.4 works with both Java versions
5. **Spring Boot**: The deprecated Spring Boot 2.3.12 requires Java 8

## 🚀 **Quick Commands**

```bash
# Current project workflow
java8 && ./gradlew build && ./run-app.sh

# Module testing
java8 && ./add.sh 10 5

# Version checking
javalist

# Switch for modern development
java17
```

Your Java environment is now fully configured for both legacy and modern development! 🎉