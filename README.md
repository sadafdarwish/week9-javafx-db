# Week 9 JavaFX + MySQL Database Lab

This project demonstrates a JavaFX application connected to a MySQL database using JDBC.

## 👩‍💻 Features
- Submit and read employment applications
- Displays saved data in a TextArea on the right
- Connects to MySQL database using JDBC

## 🗄️ Database Setup
Run the following commands in MySQL Workbench:

```sql
CREATE DATABASE week9_labwork_sadaf;
USE week9_labwork_sadaf;

CREATE TABLE applicants (
  id INT AUTO_INCREMENT PRIMARY KEY,
  firstname VARCHAR(50),
  lastname VARCHAR(50),
  email VARCHAR(100),
  position VARCHAR(100)
);
