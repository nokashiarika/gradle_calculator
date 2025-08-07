package com.example.addition;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for addition module
 * @deprecated Using older Spring Boot configuration patterns
 */
@Configuration
@ComponentScan(basePackages = "com.example.addition")
@Deprecated
public class AdditionConfiguration {
}