📌 Project Overview
This project demonstrates how to delete a student record from a MySQL database using Java JDBC.
The record is removed based on the student ID using PreparedStatement.
This task represents a common DELETE operation in database-driven Java applications.

🛠 Technologies Used
Java
JDBC (Java Database Connectivity)
MySQL
MySQL Connector/J
IDE: IntelliJ 

📂 Database Details
Database Name: studentdb
Table Name: students
Table Structure
Column	Data Type
id	INT
name	VARCHAR
age	INT
marks	INT

✨ Features
Establish JDBC connection with MySQL
Delete student record using student ID
Uses PreparedStatement to prevent SQL Injection
Displays deletion status message

⚙️ Prerequisites
Before running the project, ensure:
Java JDK installed
MySQL Server running
MySQL Connector/J added to project
Basic knowledge of Java & SQL

🚀 How the Program Works
Load MySQL JDBC Driver
Establish database connection
Accept student ID from user
Execute DELETE query using PreparedStatement
Remove record from database
Close the connection

🧑‍💻 Sample Input
Enter Student ID: 1

🧑‍💻 Sample Output
Student record deleted successfully!

📂 Project Use Case
This project is useful for:
JDBC beginners
College practicals & assignments
Understanding DELETE operations in Java

✅ Conclusion
This repository provides a simple and effective example of deleting student records using JDBC and MySQL, following best practices for database operations.
