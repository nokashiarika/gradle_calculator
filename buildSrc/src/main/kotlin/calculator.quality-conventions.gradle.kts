// Convention plugin for code quality tools

plugins {
    id("calculator.java-conventions")
    checkstyle
    pmd
    id("com.github.spotbugs")
}

// Checkstyle configuration
checkstyle {
    toolVersion = "10.3.4"
    configFile = file("${rootProject.projectDir}/config/checkstyle/checkstyle.xml")
    isIgnoreFailures = false
    maxWarnings = 0
}

// PMD configuration
pmd {
    toolVersion = "6.55.0"
    isConsoleOutput = true
    ruleSetFiles = files("${rootProject.projectDir}/config/pmd/ruleset.xml")
    ruleSets = listOf() // Clear default rule sets
    isIgnoreFailures = false
}

// SpotBugs configuration
spotbugs {
    toolVersion.set("4.7.3")
    effort.set(com.github.spotbugs.snom.Effort.MAX)
    reportLevel.set(com.github.spotbugs.snom.Confidence.LOW)
    excludeFilter.set(file("${rootProject.projectDir}/config/spotbugs/exclude.xml"))
}

tasks.spotbugsMain {
    reports.create("html") {
        required.set(true)
        outputLocation.set(file("${buildDir}/reports/spotbugs/main.html"))
    }
}

tasks.spotbugsTest {
    reports.create("html") {
        required.set(true)
        outputLocation.set(file("${buildDir}/reports/spotbugs/test.html"))
    }
}

// Custom quality tasks
tasks.register("qualityCheck") {
    description = "Runs all quality checks"
    group = "verification"
    dependsOn("check", "checkstyleMain", "checkstyleTest", "pmdMain", "pmdTest", "spotbugsMain", "spotbugsTest")
}

tasks.register("qualityReport") {
    description = "Generates a consolidated quality report"
    group = "reporting"
    dependsOn("qualityCheck")
    
    doLast {
        val reportDir = file("${buildDir}/reports/quality")
        reportDir.mkdirs()
        
        val reportFile = file("${reportDir}/quality-summary.html")
        reportFile.writeText("""
        <!DOCTYPE html>
        <html>
        <head><title>Quality Report - ${project.name}</title></head>
        <body>
        <h1>Quality Report for ${project.name}</h1>
        <h2>Reports Available:</h2>
        <ul>
            <li><a href="../checkstyle/main.html">Checkstyle Main</a></li>
            <li><a href="../checkstyle/test.html">Checkstyle Test</a></li>
            <li><a href="../pmd/main.html">PMD Main</a></li>
            <li><a href="../pmd/test.html">PMD Test</a></li>
            <li><a href="../spotbugs/main.html">SpotBugs Main</a></li>
            <li><a href="../spotbugs/test.html">SpotBugs Test</a></li>
            <li><a href="../jacoco/test/html/index.html">JaCoCo Coverage</a></li>
        </ul>
        <p>Generated at: ${java.time.LocalDateTime.now()}</p>
        </body>
        </html>
        """.trimIndent())
        
        println("Quality report generated: ${reportFile.absolutePath}")
    }
}