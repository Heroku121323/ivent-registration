package com.event.registration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for Event Registration System
 */
@SpringBootApplication
public class EventRegistrationApplication {

    public static void main(String[] args) {
        SpringApplication.run(EventRegistrationApplication.class, args);
        System.out.println("\n==============================================");
        System.out.println("🎉 Event Registration Application Started!");
        System.out.println("==============================================");
        System.out.println("📍 URL: http://localhost:8080");
        System.out.println("🗄️  H2 Console: http://localhost:8080/h2-console");
        System.out.println("==============================================\n");
    }
}

