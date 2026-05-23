# ✈️ SkyWings - Voice Enabled Airline Reservation System

SkyWings is a real-time airline reservation system developed using Java Servlets, MySQL, HTML/CSS, JavaScript, Python Flask, and Vosk Speech Recognition. The project aims to simplify the flight booking process through both traditional form-based interaction and voice-command-based booking functionality.

The system provides separate functionalities for Users and Admins, including flight booking, booking cancellation, booking history management, admin flight management, and automatic PDF ticket generation.

---

# 📌 Project Features

## 👤 User Features
- User Registration and Login
- Flight Booking
- Voice Command Flight Booking
- Flight Cancellation
- Booking History Viewing
- Automatic PDF Ticket Generation
- Session-Based Authentication

## 👨‍💼 Admin Features
- Admin Login
- Add Flights
- Manage Flights
- Delete Flights
- View All User Bookings

## 🎙️ Voice Recognition Features
- Offline Voice Recognition using Vosk API
- Voice-Based Booking Form Auto Fill
- Voice-Based Booking Cancellation
- Flask API Integration with Java Frontend

---

# 🛠️ Technologies Used

## Frontend
- HTML5
- CSS3
- JavaScript

## Backend
- Java Servlets
- JDBC
- Apache Tomcat 10

## Database
- MySQL 8.0

## Voice Recognition
- Python Flask
- Vosk Speech Recognition API

## PDF Generation
- iText PDF Library

---

# 📂 Project Structure

```text
SkyWings_Final_Project
│
├── skywings-java-app
│   ├── src/main/java
│   ├── src/main/webapp
│   ├── build
│   └── WEB-INF
│
├── voice-server
│   ├── voice_server.py
│   └── vosk-model-en-us-0.22
│
├── DATABASE_SETUP.sql
├── SETUP_GUIDE.md
└── README.md
```

Detailed setup instructions:
👉 See SETUP_GUIDE.md

Database setup:
👉 Run DATABASE_SETUP.sql

## Voice Recognition
Voice booking uses Vosk offline speech recognition with Flask API integration.

## Developed By
Harshitha Thanniru

## License
This project is developed for academic and educational purposes only.
