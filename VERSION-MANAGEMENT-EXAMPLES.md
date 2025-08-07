# Gradle Multi-Module Version Management Examples

This document demonstrates various approaches to managing versions and dependencies across multiple modules in a Gradle project.

## Table of Contents
1. [Version Properties in gradle.properties](#version-properties)
2. [Module-Specific Versions](#module-specific-versions)
3. [Dependency Declaration Syntaxes](#dependency-syntaxes)
4. [Version Catalogs (Gradle 7+)](#version-catalogs)
5. [Best Practices](#best-practices)

## Version Properties

### gradle.properties Approach
We use `gradle.properties` to centralize version management:

```properties
# Core project versions
projectVersion=1.0.0
coreModuleVersion=1.0.0
additionModuleVersion=1.1.0
subtractionModuleVersion=1.0.5
testsModuleVersion=1.0.0

# Framework versions
springBootVersion=2.3.12.RELEASE
hibernateVersion=5.4.32.Final
```

### Using Properties in build.gradle
```gradle
// Root build.gradle
allprojects {
    version = "${projectVersion}"
}

dependencies {
    implementation "org.hibernate:hibernate-core:${hibernateVersion}"
}
```

## Module-Specific Versions

### Individual Module Versions
Each module can override the global version:

```gradle
// addition-module/build.gradle
version = "${additionModuleVersion}"  // 1.1.0

// subtraction-module/build.gradle  
version = "${subtractionModuleVersion}"  // 1.0.5
```

### Version-Based Conditional Dependencies
```gradle
// Conditional dependency based on module version
if (version.endsWith('-SNAPSHOT')) {
    implementation 'org.slf4j:slf4j-simple:1.7.36'
}
```

## Dependency Syntaxes

### Module Dependencies

#### Standard Project Dependencies
```gradle
dependencies {
    // Basic module dependency
    implementation project(':addition-module')
    
    // With specific configuration
    implementation project(path: ':addition-module', configuration: 'default')
    
    // Runtime-only module dependency
    runtimeOnly project(':subtraction-module')
}
```

#### API vs Implementation Dependencies
```gradle
dependencies {
    // API - exposes the dependency to consumers
    api project(':addition-module')
    
    // Implementation - internal dependency, not exposed
    implementation project(':subtraction-module')
}
```

#### Version Constraints on Modules
```gradle
dependencies {
    implementation(project(':addition-module')) {
        version {
            require '[1.0.0,)'  // Require at least version 1.0.0
            prefer '1.1.0'       // Prefer version 1.1.0
        }
    }
}
```

### External Dependencies

#### Basic Dependency Declaration
```gradle
dependencies {
    // String notation
    implementation 'org.apache.commons:commons-math3:3.6.1'
    
    // Map notation
    implementation group: 'org.apache.commons', name: 'commons-math3', version: '3.6.1'
    
    // With version from properties
    implementation "org.hibernate:hibernate-core:${hibernateVersion}"
}
```

#### Dependency Exclusions
```gradle
dependencies {
    implementation('org.springframework:spring-context:5.2.15.RELEASE') {
        exclude group: 'commons-logging', module: 'commons-logging'
    }
}
```

#### Force Specific Versions
```gradle
dependencies {
    implementation('org.slf4j:slf4j-api:1.7.36') {
        force = true  // Override version conflicts
    }
}
```

#### Platform/BOM Dependencies
```gradle
dependencies {
    // Use Spring Boot BOM for version alignment
    implementation platform('org.springframework.boot:spring-boot-dependencies:2.3.12.RELEASE')
    
    // Now you can omit versions for Spring dependencies
    implementation 'org.springframework.boot:spring-boot-starter'
}
```

### Custom Configurations
```gradle
configurations {
    customConfig
    integrationTestImplementation.extendsFrom testImplementation
}

dependencies {
    customConfig "com.google.guava:guava:31.1-jre"
    integrationTestImplementation 'org.testcontainers:junit-jupiter:1.17.6'
}
```

### Conditional Dependencies
```gradle
dependencies {
    // Property-based conditional dependency
    if (project.hasProperty('includeOptionalModules')) {
        implementation project(':optional-module')
    }
    
    // Environment-based conditional dependency
    if (System.getenv('ENVIRONMENT') == 'development') {
        implementation 'org.springframework.boot:spring-boot-devtools'
    }
}
```

## Version Catalogs (Gradle 7+)

### libs.versions.toml Structure
```toml
[versions]
spring-boot = "2.3.12.RELEASE"
junit = "5.6.3"

[libraries]
spring-boot-starter = { module = "org.springframework.boot:spring-boot-starter" }
junit-jupiter = { module = "org.junit.jupiter:junit-jupiter", version.ref = "junit" }

[bundles]
testing = ["junit-jupiter", "mockito-core"]

[plugins]
spring-boot = { id = "org.springframework.boot", version.ref = "spring-boot" }
```

### Using Version Catalog in build.gradle
```gradle
dependencies {
    // Individual libraries
    implementation libs.spring.boot.starter
    testImplementation libs.junit.jupiter
    
    // Bundles (groups of libraries)
    testImplementation libs.bundles.testing
}

plugins {
    alias(libs.plugins.spring.boot)
}
```

## Best Practices

### 1. Centralized Version Management
- Use `gradle.properties` for simple projects
- Use version catalogs for complex projects (Gradle 7+)
- Keep all versions in one place

### 2. Module Versioning Strategy
```gradle
// Different versioning strategies:

// 1. Semantic versioning per module
additionModuleVersion=1.2.0
subtractionModuleVersion=1.1.5

// 2. Synchronized versioning (all modules same version)
moduleVersion=1.0.0

// 3. Date-based versioning
moduleVersion=2023.12.01
```

### 3. Dependency Management
```gradle
// Good practices:

// 1. Use implementation over compile
implementation project(':addition-module')

// 2. Use api only when exposing dependencies
api 'org.springframework.boot:spring-boot-starter'

// 3. Use platform/BOM for version alignment
implementation platform('org.springframework.boot:spring-boot-dependencies')

// 4. Exclude unnecessary transitive dependencies
implementation('some.library:artifact:1.0') {
    exclude group: 'unwanted.group'
}
```

### 4. Configuration Management
```gradle
// Create custom configurations for different purposes
configurations {
    integrationTestImplementation.extendsFrom testImplementation
    performanceTestImplementation.extendsFrom testImplementation
    archiveConfig
}
```

### 5. Version Constraints
```gradle
dependencies {
    // Use version constraints for flexibility
    implementation('org.apache.commons:commons-lang3') {
        version {
            require '[3.0,4.0)'    // Any version from 3.0 to 4.0 (exclusive)
            prefer '3.12.0'        // Prefer this specific version
            reject '3.5', '3.6'    // Reject these versions
        }
    }
}
```

## Module Dependency Examples

### Calculator Core Module
The core module depends on all calculation modules:
```gradle
dependencies {
    api project(':addition-module')      // Exposed to consumers
    api project(':subtraction-module')   // Exposed to consumers
    implementation 'org.springframework.boot:spring-boot-starter'
}
```

### Test Module Dependencies
```gradle
dependencies {
    // Test all modules
    testImplementation project(':calculator-core')
    testImplementation project(':addition-module')
    testImplementation project(':subtraction-module')
    
    // Test-specific dependencies
    testImplementation "org.junit.jupiter:junit-jupiter:${junitVersion}"
    integrationTestImplementation 'org.testcontainers:junit-jupiter:1.17.6'
}
```

This approach gives you maximum flexibility in managing versions and dependencies across your multi-module Gradle project.