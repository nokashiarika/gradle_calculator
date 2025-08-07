// Convention plugin for Java modules in the calculator project

plugins {
    `java-library`
    `maven-publish`
    jacoco
}

// Common Java configuration
java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
    withSourcesJar()
    withJavadocJar()
}

// Common repositories
repositories {
    mavenCentral()
    gradlePluginPortal()
}

// Common dependencies for all Java modules
dependencies {
    // Use the platform for version alignment
    implementation(platform(project(":platform")))
    
    // Common test dependencies
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.mockito:mockito-core")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

// Test configuration
tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = false
        showExceptions = true
        showCauses = true
        showStackTraces = true
    }
    
    // Parallel test execution
    maxParallelForks = (Runtime.getRuntime().availableProcessors() / 2).takeIf { it > 0 } ?: 1
    
    // Memory configuration
    minHeapSize = "128m"
    maxHeapSize = "1g"
}

// Jacoco code coverage
jacoco {
    toolVersion = "0.8.7"
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    reports {
        xml.required.set(true)
        html.required.set(true)
        csv.required.set(false)
    }
}

// Publishing configuration
publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            
            pom {
                name.set(project.name)
                description.set("Calculator module: ${project.description ?: project.name}")
                
                developers {
                    developer {
                        id.set("calculator-team")
                        name.set("Calculator Development Team")
                    }
                }
            }
        }
    }
}

// Custom tasks
tasks.register("generateVersionInfo") {
    description = "Generates version information file"
    group = "build"
    
    doLast {
        val outputDir = file("${buildDir}/generated/version-info")
        outputDir.mkdirs()
        
        val versionFile = file("${outputDir}/version.properties")
        versionFile.writeText("""
            module.name=${project.name}
            module.version=${project.version}
            build.time=${java.time.Instant.now()}
            build.gradle.version=${gradle.gradleVersion}
            build.java.version=${System.getProperty("java.version")}
        """.trimIndent())
    }
}

// Include version info in JAR
tasks.processResources {
    dependsOn("generateVersionInfo")
    from("${buildDir}/generated/version-info")
}

// Dependency analysis task
tasks.register("analyzeClasspath") {
    description = "Analyzes the compile classpath for potential issues"
    group = "verification"
    
    doLast {
        val compileClasspath = configurations.compileClasspath.get()
        println("=== Classpath Analysis for ${project.name} ===")
        println("Total dependencies: ${compileClasspath.files.size}")
        
        val groupCounts = compileClasspath.files
            .mapNotNull { 
                val parts = it.name.split("-")
                if (parts.size > 1) parts[0] else null 
            }
            .groupBy { it }
            .mapValues { it.value.size }
            .toList()
            .sortedByDescending { it.second }
        
        println("Top dependency groups:")
        groupCounts.take(10).forEach { (group, count) ->
            println("  $group: $count dependencies")
        }
    }
}