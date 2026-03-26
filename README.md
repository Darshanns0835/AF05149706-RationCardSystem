🪪 Ration Card Management System (JDBC Project)

📌 Overview

This is a Java JDBC-based console application that performs CRUD operations (Create, Read, Update, Delete) on a MySQL database for managing ration card details.

The system allows users to:

- Add new ration cards
- View a specific ration card
- View all ration cards
- Update existing records
- Delete records

---

🛠️ Technologies Used

- Java (Core Java)
- JDBC (Java Database Connectivity)
- MySQL Database
- MySQL Connector/J (JDBC Driver)

---

📁 Project Structure

RationCardSystem/
│── DBConnection.java     # Handles database connection
│── RationCardDAO.java   # Contains all CRUD operations
│── Main.java            # User interface (menu-driven program)
│── mysql-connector-j.jar

---

🗄️ Database Setup

Step 1: Create Database

CREATE DATABASE ration_db;
USE ration_db;

Step 2: Create Table

CREATE TABLE ration_card (
    card_id     INT PRIMARY KEY AUTO_INCREMENT,
    holder_name VARCHAR(100),
    address     VARCHAR(200),
    members     INT,
    card_type   VARCHAR(10),
    mobile      VARCHAR(15)
);

---

🔌 Database Configuration

Open "DBConnection.java" and update:

String url  = "jdbc:mysql://localhost:3306/ration_db";
String user = "root";
String pass = "yourpassword";

---

▶️ How to Run the Project

Step 1: Add JDBC Driver

- Download MySQL Connector JAR
- Add it to your project build path

Step 2: Compile

javac -cp ".;mysql-connector-j-8.x.jar" DBConnection.java RationCardDAO.java Main.java

Step 3: Run

java -cp ".;mysql-connector-j-8.x.jar" Main

👉 For Linux/Mac, replace ";" with ":"

---

💻 Features

- 📥 Insert new ration card
- 🔍 View ration card by ID
- 📋 Display all records
- ✏️ Update ration card details
- ❌ Delete ration card
- 📊 Simple console-based UI

---

🧠 Concepts Covered

- JDBC Connectivity
- PreparedStatement
- SQL CRUD Operations
- Exception Handling
- User Input Handling (Scanner)

---

⚠️ Notes

- Ensure MySQL server is running
- Check database credentials before running
- Add JDBC driver properly, otherwise you'll get driver errors

---

🚀 Future Enhancements

- GUI using Swing/JavaFX
- Search by name or mobile
- Input validation
- Authentication system
- Export data to file (CSV/PDF)

---

🙌 Author

Darshan NS

---

⭐ If you like this project

Give it a ⭐ on GitHub and share with others!

---
