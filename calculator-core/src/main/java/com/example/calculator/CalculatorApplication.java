package com.example.calculator;

import com.example.addition.AdditionConfiguration;
import com.example.subtraction.SubtractionConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Main Spring Boot application using deprecated patterns
 * @deprecated Using older Spring Boot application structure
 */
@SpringBootApplication(scanBasePackages = "com.example")
@EnableTransactionManagement
@Import({AdditionConfiguration.class, SubtractionConfiguration.class})
@Deprecated
public class CalculatorApplication {
    
    /**
     * Main method using deprecated startup patterns
     * @deprecated Using older application startup
     */
    @Deprecated
    public static void main(String[] args) {
        // Old-style system property setting
        System.setProperty("spring.jpa.hibernate.ddl-auto", "create-drop");
        System.setProperty("spring.h2.console.enabled", "true");
        System.setProperty("spring.datasource.url", "jdbc:h2:mem:calculatordb");
        System.setProperty("spring.datasource.driverClassName", "org.h2.Driver");
        System.setProperty("spring.datasource.username", "sa");
        System.setProperty("spring.datasource.password", "");
        
        // Deprecated way of setting logging level
        System.setProperty("logging.level.com.example", "DEBUG");
        System.setProperty("logging.level.org.hibernate.SQL", "DEBUG");
        
        SpringApplication app = new SpringApplication(CalculatorApplication.class);
        
        // Old-style configuration
        app.setAdditionalProfiles("deprecated");
        
        app.run(args);
        
        System.out.println("========================================");
        System.out.println("🚨 DEPRECATED CALCULATOR APPLICATION 🚨");
        System.out.println("========================================");
        System.out.println("Application started with deprecated patterns");
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("H2 Console: http://localhost:8080/h2-console");
        System.out.println("API Health: http://localhost:8080/api/calculator/health");
        System.out.println("========================================");
    }
}