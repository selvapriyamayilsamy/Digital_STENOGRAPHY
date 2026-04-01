# 🔐 Steganography Web Application

A modern web application for hiding and revealing secret messages within images using LSB (Least Significant Bit) steganography technique.

## 🚀 How to Run

### Prerequisites
- **Java 17 or higher** (Java 23 recommended)
- **Maven** (or use included Maven wrapper)

### Running the Application

#### Option 1: Using Maven Wrapper (Recommended - No Maven installation needed)

**Windows:**
```cmd
cd STENOGRAPHY-main\steganography\steganography
.\mvnw.cmd spring-boot:run
```

**Mac/Linux:**
```bash
cd STENOGRAPHY-main/steganography/steganography
./mvnw spring-boot:run
```

#### Option 2: Using Maven (if installed)
```bash
cd STENOGRAPHY-main/steganography/steganography
mvn spring-boot:run
```

#### Option 3: Using IDE
1. Open the project in IntelliJ IDEA / Eclipse / VS Code
2. Navigate to `SteganographyApplication.java`
3. Right-click → Run 'SteganographyApplication'

### Access the Application
Once running, open your browser and navigate to:
```
http://localhost:8080
```

## 🎯 Features

### ✅ Encode (Hide Message)
- Upload any image (PNG recommended)
- Enter your secret message
- Click "Encode & Download"
- Download the encoded image with hidden message

### ✅ Decode (Reveal Message)
- Upload an encoded PNG image
- Click "Decode Message"
- View the extracted secret message

## 🏗️ Architecture

This is a **full-stack application** running on a single Spring Boot server:

```
┌─────────────────────────────────────────┐
│     Spring Boot Application             │
│     (Port 8080)                         │
├─────────────────────────────────────────┤
│  FRONTEND (Thymeleaf Templates)         │
│  - index.html (Main UI)                 │
│  - CSS styling (embedded)               │
├─────────────────────────────────────────┤
│  BACKEND (Spring MVC)                   │
│  - SteganographyController.java         │
│  - SteganographyService.java            │
├─────────────────────────────────────────┤
│  EMBEDDED SERVER                        │
│  - Apache Tomcat                        │
└─────────────────────────────────────────┘
```

### Key Components

1. **SteganographyApplication.java** - Main entry point
2. **SteganographyController.java** - Handles HTTP requests (GET/POST)
3. **SteganographyService.java** - Core steganography logic (encode/decode)
4. **index.html** - Modern responsive UI with both encode/decode forms

## 🔧 How It Works

### LSB Steganography Technique

**Encoding Process:**
1. Convert secret message to binary bits
2. Read each pixel of the cover image
3. Modify the Least Significant Bit (LSB) of the blue channel
4. Embed one message bit per pixel
5. Add delimiter `_EOF_` to mark end of message
6. Save as PNG (lossless format)

**Decoding Process:**
1. Read each pixel of the encoded image
2. Extract LSB from blue channel
3. Reconstruct bytes from collected bits
4. Convert bytes back to text
5. Stop when `_EOF_` delimiter is found

### Why PNG?
- **Lossless compression** - preserves hidden data
- **JPEG uses lossy compression** - destroys hidden message
- Always use PNG for steganography!

## 📁 Project Structure

```
steganography/
├── src/
│   ├── main/
│   │   ├── java/com/example/steganography/
│   │   │   ├── SteganographyApplication.java    # Main entry point
│   │   │   ├── SteganographyController.java     # REST endpoints
│   │   │   └── SteganographyService.java        # Business logic
│   │   └── resources/
│   │       ├── templates/
│   │       │   └── index.html                   # Frontend UI
│   │       └── application.properties           # Config
│   └── test/
├── pom.xml                                      # Maven dependencies
└── README.md                                    # This file
```

## 🛠️ Technologies Used

- **Backend:** Spring Boot 3.5.4, Java 17+
- **Frontend:** Thymeleaf, HTML5, CSS3
- **Server:** Embedded Tomcat
- **Build Tool:** Maven
- **Image Processing:** Java AWT, ImageIO

## 📝 API Endpoints

| Method | Endpoint | Description | Returns |
|--------|----------|-------------|---------|
| GET | `/` | Main page with encode/decode forms | HTML page |
| POST | `/encode` | Hide message in image | PNG file download |
| POST | `/decode` | Extract message from image | HTML with message |

## 🎨 UI Features

- ✨ Modern gradient design
- 📱 Responsive layout (mobile-friendly)
- 🎯 Side-by-side encode/decode cards
- 🔄 Smooth animations and transitions
- ✅ Real-time success/error feedback
- 💡 Helpful tips and instructions

## 🔒 Security Notes

- Messages are hidden, not encrypted
- Anyone with the encoded image can extract the message
- For true security, encrypt your message before encoding
- Use strong passwords if implementing encryption

## 🐛 Troubleshooting

### Port 8080 already in use
```bash
# Find and kill process using port 8080
# Windows:
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Mac/Linux:
lsof -ti:8080 | xargs kill -9
```

### Maven wrapper not working
- Ensure `.mvn/wrapper/maven-wrapper.properties` exists
- Or install Maven globally and use `mvn` instead of `./mvnw`

### Image too small error
- Use larger images (minimum 100x100 pixels recommended)
- Message size depends on image size (1 bit per pixel)

## 📄 License

This project is for educational purposes.

## 👨‍💻 Author

Steganography Web Application - Spring Boot Implementation

---

**Happy Hiding! 🕵️‍♂️**
