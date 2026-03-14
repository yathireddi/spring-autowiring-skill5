package com.skill5.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

// Task 5b: Java configuration class with @Configuration and @ComponentScan
// This tells Spring to scan com.skill5.beans package for @Component classes
@Configuration
@ComponentScan(basePackages = "com.skill5.beans")
public class AppConfig {
    // No manual bean definitions needed
    // Spring auto-detects @Component classes and wires them using @Autowired
}
