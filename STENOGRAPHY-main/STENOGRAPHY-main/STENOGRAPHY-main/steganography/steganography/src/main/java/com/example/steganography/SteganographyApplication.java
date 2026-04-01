package com.example.steganography;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ========================================
 * STEGANOGRAPHY WEB APPLICATION
 * ========================================
 * 
 * MAIN ENTRY POINT - This starts the entire application
 * 
 * HOW TO RUN THIS APPLICATION:
 * ----------------------------
 * 
 * OPTION 1: Using Maven Wrapper (Recommended)
 * Windows:  .\mvnw.cmd spring-boot:run
 * Mac/Linux: ./mvnw spring-boot:run
 * 
 * OPTION 2: Using Maven (if installed)
 * mvn spring-boot:run
 * 
 * OPTION 3: Using IDE
 * Right-click this file -> Run 'SteganographyApplication'
 * 
 * WHAT HAPPENS WHEN YOU RUN:
 * --------------------------
 * 1. Spring Boot starts embedded Tomcat server on port 8080
 * 2. Application serves both frontend (HTML/CSS) and backend (REST APIs)
 * 3. Open browser: http://localhost:8080
 * 4. You'll see the steganography UI with encode/decode forms
 * 
 * ARCHITECTURE:
 * -------------
 * - Frontend: Thymeleaf templates (src/main/resources/templates/)
 * - Backend: Spring MVC Controllers (SteganographyController.java)
 * - Business Logic: Service layer (SteganographyService.java)
 * - Server: Embedded Tomcat (no separate server needed)
 * 
 * FEATURES:
 * ---------
 * ✅ Hide secret messages in images (LSB steganography)
 * ✅ Extract hidden messages from encoded images
 * ✅ Modern, responsive web UI
 * ✅ File upload/download functionality
 * ✅ Real-time error handling
 */
@SpringBootApplication
public class SteganographyApplication {
	public static void main(String[] args) {
		// Start the Spring Boot application
		SpringApplication.run(SteganographyApplication.class, args);
		
		System.out.println("\n========================================");
		System.out.println("🚀 Steganography App is Running!");
		System.out.println("========================================");
		System.out.println("📱 Open in browser: http://localhost:8080");
		System.out.println("🛑 Press Ctrl+C to stop the server");
		System.out.println("========================================\n");
	}

}
