# HoteL_Reservation_System_JDBC

The Hotel Reservation System is a simple Java console-based application that allows users to manage hotel room reservations using JDBC (Java Database Connectivity) with a MySQL database.
It demonstrates CRUD operations — Create, Read, Update, and Delete — using SQL queries directly from Java.

✅ Reserve a new room

📖 View all existing reservations

🔍 Get room number by reservation ID and guest name

✏️ Update existing reservation details

❌ Delete a reservation

🚪 Exit the system gracefully

Language: Java (JDK 8 or higher)

Database: MySQL

Connectivity: JDBC (MySQL Connector/J)

IDE (optional): Eclipse / IntelliJ IDEA / VS Code

Database Setup

-->Create the database
CREATE DATABASE hotel_db;
-->Use the database
USE hotel_db;
Create the table
-->CREATE TABLE reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    guest_name VARCHAR(100) NOT NULL,
    room_number INT NOT NULL,
    contact_number VARCHAR(15),
    reservation_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP


