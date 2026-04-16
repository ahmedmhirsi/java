package com.smartnexus.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * SmartNexus Web Application - Spring Boot Entry Point
 * Modern Java web frontend with Thymeleaf
 */
@SpringBootApplication(scanBasePackages = {"com.smartnexus"})
public class SmartNexusWebApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(SmartNexusWebApplication.class, args);
        System.out.println("🚀 SmartNexus Web started!");
        System.out.println("📱 Access at: http://localhost:8080");
    }
}
