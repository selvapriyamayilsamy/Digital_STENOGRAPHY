package com.example.steganography;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * ========================================
 * STEGANOGRAPHY SERVICE - BUSINESS LOGIC
 * ========================================
 * 
 * This service handles the core steganography algorithms:
 * - ENCODE: Hide secret messages inside images
 * - DECODE: Extract hidden messages from images
 * 
 * TECHNIQUE: LSB (Least Significant Bit) Steganography
 * -----------------------------------------------------
 * - Hides data in the least significant bit of each pixel's blue channel
 * - Minimal visual impact (changes are imperceptible to human eye)
 * - Works best with PNG format (lossless compression)
 * 
 * HOW IT WORKS:
 * -------------
 * ENCODING:
 * 1. Convert secret message to binary bits
 * 2. For each pixel, modify the LSB of blue channel with one message bit
 * 3. Continue until entire message is embedded
 * 4. Add delimiter "_EOF_" to mark end of message
 * 
 * DECODING:
 * 1. Extract LSB from each pixel's blue channel
 * 2. Reconstruct bytes from collected bits
 * 3. Convert bytes back to text
 * 4. Stop when delimiter "_EOF_" is found
 */
@Service
public class SteganographyService {
    // Delimiter to mark the end of hidden message
    private static final String END_OF_MESSAGE_DELIMITER = "_EOF_";
    /**
     * ENCODE: Hide a secret message inside an image
     * 
     * @param coverImageFile - Original image to hide message in
     * @param secretMessage - Text message to hide
     * @return byte[] - Encoded PNG image with hidden message
     * @throws IOException if image processing fails
     */
    public byte[] encode(MultipartFile coverImageFile, String secretMessage) throws IOException {
        BufferedImage image = ImageIO.read(coverImageFile.getInputStream());
        String messageWithDelimiter = secretMessage + END_OF_MESSAGE_DELIMITER;
        byte[] messageBytes = messageWithDelimiter.getBytes(StandardCharsets.UTF_8);
        int messageBitIndex = 0;
        int messageByteIndex = 0;
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                if (messageByteIndex >= messageBytes.length) {
                    // All message bytes embedded, save and return the new image
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    ImageIO.write(image, "PNG", baos);
                    return baos.toByteArray();
                }
                int pixel = image.getRGB(x, y);
                int currentMessageByte = messageBytes[messageByteIndex];
                // Get the bit to embed from the message
                int messageBit = (currentMessageByte >> (7 - messageBitIndex)) & 1;
                // Embed the bit into the LSB of the blue channel
                pixel = (pixel & 0xFFFFFFFE) | messageBit;
                image.setRGB(x, y, pixel);
                messageBitIndex++;
                if (messageBitIndex == 8) {
                    messageBitIndex = 0;
                    messageByteIndex++;
                }
            }
        }
        // Should not be reached if image is large enough
        throw new IOException("Image is not large enough to hold the message.");
    }
    /**
     * DECODE: Extract hidden message from an encoded image
     * 
     * @param stegoImageFile - Encoded PNG image containing hidden message
     * @return String - The extracted secret message
     * @throws IOException if image processing fails
     */
    public String decode(MultipartFile stegoImageFile) throws IOException {
        BufferedImage image = ImageIO.read(stegoImageFile.getInputStream());
        StringBuilder extractedBits = new StringBuilder();
        StringBuilder messageBuilder = new StringBuilder();
        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                int pixel = image.getRGB(x, y);
                int lsb = pixel & 1; // Extract the LSB
                extractedBits.append(lsb);
                if (extractedBits.length() == 8) {
                    int byteValue = Integer.parseInt(extractedBits.toString(), 2);
                    messageBuilder.append((char) byteValue);
                    extractedBits.setLength(0); // Reset for the next byte
                    // Check if the delimiter is found
                    if (messageBuilder.toString().endsWith(END_OF_MESSAGE_DELIMITER)) {
                        return messageBuilder.substring(0, messageBuilder.length() - END_OF_MESSAGE_DELIMITER.length());
                    }
                }
            }
        }
        return "No secret message found.";
    }
}
