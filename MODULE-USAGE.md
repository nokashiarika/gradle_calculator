# Using Calculator Modules

## ✅ **YES! You can perform addition and subtraction directly through Gradle modules**

Your deprecated calculator application has a **multi-module architecture** where each operation (addition, subtraction) is contained in its own independent module. Here are all the ways to use them:

## 🏗️ **Module Architecture**

```
gradle-calculator/
├── addition-module/       ✨ Standalone addition logic
├── subtraction-module/    ✨ Standalone subtraction logic  
├── calculator-core/       🌐 Web API (uses both modules)
└── tests/                🧪 Tests for all modules
```

## 🚀 **Ways to Use the Modules**

### **Method 1: Shell Scripts (Easiest)**
```bash
# Addition
./add.sh 10 5
./add.sh 15.75 4.25

# Subtraction  
./subtract.sh 25 8
./subtract.sh 100.5 25.3
```

### **Method 2: Direct Gradle Tasks**
```bash
# Quick addition (two numbers)
./gradlew :addition-module:add -Pa=10 -Pb=5

# Quick subtraction (two numbers)
./gradlew :subtraction-module:subtract -Pa=25 -Pb=8
```

### **Method 3: Multiple Number Operations**
```bash
# Multiple addition: 1 + 2 + 3 + 4 + 5
./gradlew :addition-module:runAddition -Pargs="1 2 3 4 5"

# Multiple subtraction: 100 - 10 - 5 - 3
./gradlew :subtraction-module:runSubtraction -Pargs="100 10 5 3"
```

### **Method 4: Via Web API (Full Stack)**
```bash
# Start the web application
./run-app.sh

# Use the REST API (in another terminal)
curl "http://localhost:8080/api/calculator/add?a=10&b=5"
curl -X POST http://localhost:8080/api/calculator/calculate \
  -H "Content-Type: application/json" \
  -d '{"firstOperand":25,"secondOperand":8,"operation":"subtraction"}'
```

## 🎯 **Demo All Methods**

Run the comprehensive demo:
```bash
./demo-modules.sh
```

## 🔧 **How It Works**

### **Module Independence**
- Each module (`addition-module`, `subtraction-module`) contains:
  - ✅ **Service Classes**: Business logic for the operation
  - ✅ **Calculator Classes**: Command-line interfaces  
  - ✅ **Gradle Tasks**: Direct execution tasks
  - ✅ **Spring Configuration**: For use in the web app

### **Integration Points**
- **calculator-core** imports both modules as dependencies
- **Web API** uses the service classes via dependency injection
- **Command-line tools** run the modules independently
- **Tests** verify both standalone and integrated functionality

## 📊 **Module Features**

| Module | Standalone CLI | Gradle Tasks | Web API | Tests |
|--------|---------------|--------------|---------|-------|
| addition-module | ✅ | ✅ | ✅ | ✅ |
| subtraction-module | ✅ | ✅ | ✅ | ✅ |
| calculator-core | ➖ | ✅ | ✅ | ✅ |

## 🚨 **Deprecated Pattern Benefits**

This **deprecated multi-module approach** demonstrates:

1. **Separation of Concerns**: Each operation in its own module
2. **Reusability**: Modules can be used independently or together
3. **Multiple Interfaces**: CLI, Gradle tasks, and web API
4. **Legacy Compatibility**: Works with Java 8 + Spring Boot 2.3.12
5. **Educational Value**: Shows evolution from modular to monolithic patterns

## 🎓 **Educational Note**

While this multi-module approach was common in **2020-2021**, modern Spring Boot applications typically use:
- **Single modules** with service classes
- **Component scanning** instead of explicit imports
- **Modern testing** patterns
- **Java 17+** with newer Spring Boot versions

This project intentionally uses **deprecated patterns** for educational purposes! 🎯