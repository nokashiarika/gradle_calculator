// Convention plugin for Spring Boot applications in the calculator project

plugins {
    id("calculator.java-conventions")
    id("org.springframework.boot")
    id("io.spring.dependency-management")
}

// Spring Boot specific configuration
springBoot {
    buildInfo {
        properties {
            additional = mapOf(
                "module.name" to project.name,
                "custom.build.time" to java.time.Instant.now().toString()
            )
        }
    }
}

// Common Spring Boot dependencies
dependencies {
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-actuator")
    
    // Development tools
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    
    // Configuration processor
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")
    
    // Test dependencies
    testImplementation("org.springframework.boot:spring-boot-starter-test") {
        exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
    }
}

// Actuator configuration
tasks.register("actuatorInfo") {
    description = "Shows available actuator endpoints"
    group = "help"
    
    doLast {
        println("""
        === Spring Boot Actuator Endpoints ===
        Health: /actuator/health
        Info: /actuator/info
        Metrics: /actuator/metrics
        Beans: /actuator/beans
        Env: /actuator/env
        ConfigProps: /actuator/configprops
        
        Add management.endpoints.web.exposure.include=* to expose all endpoints
        """.trimIndent())
    }
}

// Custom Spring Boot tasks
tasks.register("generateSpringMetadata") {
    description = "Generates Spring Boot metadata"
    group = "build"
    
    doLast {
        val metadataDir = file("${buildDir}/generated/spring-metadata")
        metadataDir.mkdirs()
        
        val metadataFile = file("${metadataDir}/spring-configuration-metadata.json")
        metadataFile.writeText("""
        {
          "groups": [
            {
              "name": "calculator.${project.name}",
              "type": "com.example.calculator.${project.name}.Configuration",
              "description": "Configuration properties for ${project.name} module"
            }
          ]
        }
        """.trimIndent())
    }
}

// Include Spring metadata in JAR
tasks.processResources {
    dependsOn("generateSpringMetadata")
    from("${buildDir}/generated/spring-metadata")
}