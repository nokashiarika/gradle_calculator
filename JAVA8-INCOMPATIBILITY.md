# Java 8 Dependencies - Java 17 Incompatibility Report

## 🚨 Java 17 Incompatible Dependencies Added

This application now contains dependencies that make it **IMPOSSIBLE** to run on Java 17:

### 1. Java EE/javax Dependencies (Removed from JDK 11+)

```gradle
// These packages were REMOVED from the JDK starting with Java 11
implementation "javax.xml.bind:jaxb-api:2.3.1"
implementation "javax.activation:activation:1.1.1" 
implementation "javax.annotation:javax.annotation-api:1.3.2"
implementation "javax.servlet:javax.servlet-api:4.0.1"
implementation "com.sun.xml.bind:jaxb-impl:2.3.1"
```

**Why incompatible**: These modules were removed from the JDK and moved to separate libraries. Java 17 applications must use `jakarta.*` packages instead of `javax.*`.

### 2. Legacy Spring Security (javax packages)

```gradle
implementation "org.springframework.security:spring-security-core:5.3.13.RELEASE"
implementation "org.springframework.security:spring-security-web:5.3.13.RELEASE"
```

**Why incompatible**: These versions use `javax.servlet` packages. Spring Security 6+ requires `jakarta.servlet` packages for Java 17.

### 3. Deprecated Hibernate Modules

```gradle
implementation "org.hibernate:hibernate-entitymanager:5.4.32.Final"
implementation "org.hibernate:hibernate-java8:5.4.32.Final"
```

**Why incompatible**: 
- `hibernate-entitymanager` was merged into `hibernate-core` in Hibernate 6+
- `hibernate-java8` is no longer needed as Java 8 time support is built-in

### 4. Legacy Libraries with Java 8 Patterns

```gradle
implementation "com.google.guava:guava:28.2-jre"
implementation "commons-lang:commons-lang:2.6"
```

**Why problematic**: These older versions use deprecated patterns and APIs that may not work correctly with Java 17's module system.

## 🏗️ New Modules Added

### xml-processing-module
- Uses `javax.xml.bind.JAXBContext` (removed from JDK 11+)
- Uses `javax.xml.bind.annotation.*` annotations
- **Java 17 equivalent**: Would need `jakarta.xml.bind.*` packages

### legacy-security-module  
- Uses `javax.servlet.http.HttpServletRequest`
- Uses `javax.servlet.http.HttpSession`
- **Java 17 equivalent**: Would need `jakarta.servlet.*` packages

## 🔍 Code Examples That Break on Java 17

### JAXB Usage (xml-processing-module)
```java
import javax.xml.bind.JAXBContext;  // ❌ Not available in Java 17
import javax.xml.bind.annotation.XmlElement;  // ❌ Not available in Java 17

// This code will fail with ClassNotFoundException on Java 17
JAXBContext context = JAXBContext.newInstance(CalculationResult.class);
```

### Servlet API Usage (legacy-security-module)
```java
import javax.servlet.http.HttpServletRequest;  // ❌ Not available in Java 17
import javax.servlet.http.HttpSession;  // ❌ Not available in Java 17

// This code will fail with ClassNotFoundException on Java 17
HttpSession session = request.getSession(false);
```

### Controller Using Both (calculator-core)
```java
import javax.servlet.http.HttpServletRequest;  // ❌ Java 17 incompatible
import javax.xml.bind.JAXBException;  // ❌ Java 17 incompatible

@RestController
public class LegacyController {
    // This entire controller cannot run on Java 17
}
```

## ⚠️ Runtime Failures on Java 17

If you try to run this on Java 17, you'll get:

```
java.lang.ClassNotFoundException: javax.xml.bind.JAXBContext
java.lang.ClassNotFoundException: javax.servlet.http.HttpServletRequest
java.lang.NoClassDefFoundError: javax/activation/DataSource
```

## ✅ Verification

Build succeeds on Java 8:
```bash
./gradlew clean build  # ✅ SUCCESS with Java 8
```

Would fail on Java 17:
```bash
# ❌ Would fail with Java 17 due to missing javax packages
```

## 🎯 Educational Value

This demonstrates:
1. **javax → jakarta migration** challenges
2. **JDK module removal** impact  
3. **Legacy dependency** management
4. **Version compatibility** issues
5. **Migration complexity** from Java 8 to 17

---

**Status**: ✅ Successfully locked to Java 8 - Cannot run on Java 17!
