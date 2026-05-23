CREATE DATABASE skywings_reservation;
USE skywings_reservation;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100),
    role VARCHAR(20)
);
CREATE TABLE flights (
    id INT AUTO_INCREMENT PRIMARY KEY,
    flight_no VARCHAR(20),
    source VARCHAR(100),
    destination VARCHAR(100),
    departure VARCHAR(50),
    arrival VARCHAR(50),
    seats INT,
    price INT
);

CREATE TABLE bookings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_email VARCHAR(100),
    source VARCHAR(100),
    destination VARCHAR(100),
    travel_date DATE,
    passengers INT,
    booking_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO flights 
(flight_no, source, destination, departure, arrival, seats, price)
VALUES
('SK101', 'Hyderabad', 'Chennai', '10:00 AM', '11:30 AM', 50, 3000),
('SK102', 'Delhi', 'Mumbai', '02:00 PM', '04:30 PM', 40, 4500),
('SK103', 'Bangalore', 'Kolkata', '06:00 AM', '09:00 AM', 60, 5000);