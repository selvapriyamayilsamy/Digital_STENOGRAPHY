package com.example.steganography;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

/**
 * ========================================
 * STEGANOGRAPHY WEB APPLICATION CONTROLLER
 * ========================================
 * 
 * This Spring Boot application serves BOTH frontend and backend:
 * 
 * HOW TO RUN:
 * -----------
 * 1. Navigate to project directory: cd STENOGRAPHY-main/steganography/steganography
 * 2. Run: .\mvnw.cmd spring-boot:run (Windows) or ./mvnw spring-boot:run (Mac/Linux)
 * 3. Open browser: http://localhost:8080
 * 
 * ARCHITECTURE:
 * -------------
 * - FRONTEND: HTML/CSS templates in src/main/resources/templates/
 *   - Thymeleaf template engine renders dynamic HTML pages
 *   - index.html contains the main UI with encode/decode forms
 * 
 * - BACKEND: This Spring Boot controller handles:
 *   - Serving HTML pages (GET requests)
 *   - Processing form submissions (POST requests)
 *   - Business logic via SteganographyService
 * 
 * - EMBEDDED SERVER: Tomcat runs on port 8080
 *   - No separate frontend/backend servers needed
 *   - Everything runs in one Spring Boot application
 * 
 * ENDPOINTS:
 * ----------
 * GET  /           -> Serves main page (index.html)
 * POST /encode     -> Hides message in image, returns PNG file
 * POST /decode     -> Extracts message from image, displays on page
 */
@Controller
public class SteganographyController {

    @Autowired
    private SteganographyService steganographyService;

    /**
     * FRONTEND ENDPOINT: Home/Landing Page
     * ------------------------------------
     * GET http://localhost:8080/
     * 
     * This serves the landing page where users choose between encode or decode.
     * 
     * @return "home" - tells Spring to render templates/home.html
     */
    @GetMapping("/")
    public String home() {
        return "home"; // Serves templates/home.html
    }

    /**
     * FRONTEND ENDPOINT: Encode Page
     * -------------------------------
     * GET http://localhost:8080/encode-page
     * 
     * Displays the encode form where users can hide messages in images.
     * 
     * @return "encode" - tells Spring to render templates/encode.html
     */
    @GetMapping("/encode-page")
    public String encodePage() {
        return "encode"; // Serves templates/encode.html
    }

    /**
     * FRONTEND ENDPOINT: Decode Page
     * -------------------------------
     * GET http://localhost:8080/decode-page
     * 
     * Displays the decode form where users can extract hidden messages.
     * 
     * @return "decode" - tells Spring to render templates/decode.html
     */
    @GetMapping("/decode-page")
    public String decodePage() {
        return "decode"; // Serves templates/decode.html
    }

    /**
     * BACKEND API: Encode Message into Image
     * ---------------------------------------
     * POST http://localhost:8080/encode
     * 
     * FLOW:
     * 1. User fills form on frontend (index.html) with:
     *    - Cover image file (PNG recommended)
     *    - Secret message text
     * 2. Form submits to this endpoint via POST
     * 3. Backend receives the image and message
     * 4. SteganographyService hides message in image pixels (LSB technique)
     * 5. Returns encoded PNG file as download to browser
     * 
     * @param coverImage - The original image uploaded by user
     * @param message - The secret text to hide in the image
     * @return ResponseEntity with PNG file bytes (triggers browser download)
     */
    @PostMapping("/encode")
    public ResponseEntity<byte[]> encode(
            @RequestParam("coverImage") MultipartFile coverImage,
            @RequestParam("message") String message) {

        try {
            // Call service layer to perform steganography encoding
            byte[] encodedImageBytes = steganographyService.encode(coverImage, message);
            
            // Return the encoded image as a downloadable PNG file
            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_PNG)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"encoded_image.png\"")
                    .body(encodedImageBytes);
        } catch (IOException e) {
            // Return error response if encoding fails
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * BACKEND API: Decode Message from Image
     * ---------------------------------------
     * POST http://localhost:8080/decode
     * 
     * FLOW:
     * 1. User uploads encoded PNG image on frontend (index.html)
     * 2. Form submits to this endpoint via POST
     * 3. Backend receives the encoded image
     * 4. SteganographyService extracts hidden message from image pixels
     * 5. Message is added to Model and displayed on the same page
     * 6. Thymeleaf re-renders index.html with the decoded message
     * 
     * NOTE: Unlike /encode which returns a file, this returns an HTML page
     * with the decoded message displayed in a result box.
     * 
     * @param stegoImage - The encoded PNG image uploaded by user
     * @param model - Spring Model to pass data to the frontend template
     * @return "index" - re-renders main page with decoded message
     */
    @PostMapping("/decode")
    public String decode(
            @RequestParam("stegoImage") MultipartFile stegoImage,
            Model model) {

        try {
            // Call service layer to extract hidden message from image
            String decodedMessage = steganographyService.decode(stegoImage);
            
            // Add decoded message to model so Thymeleaf can display it
            model.addAttribute("decodedMessage", decodedMessage);
        } catch (IOException e) {
            // Add error message to model if decoding fails
            model.addAttribute("decodingError", "Error processing the image or no message found.");
        } catch (Exception e) {
            // Handle any other exceptions
            model.addAttribute("decodingError", "Unable to decode message. Make sure the image contains a hidden message.");
        }

        // Return to decode page - Thymeleaf will show the result
        return "decode";
    }
}
