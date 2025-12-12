# Mini Student Management Project

A **Java desktop application** to manage student records using a graphical user interface built with **Java Swing** and connected to a **MySQL database**.

This project allows you to **add, modify, delete and view students** with their grades and average, making it a simple but functional student management system.

---

## 🧠 Features

- Add a new student with name, surname and four grades  
- Update student information  
- Delete a student  
- Display all students in a table with calculated average  
- User‑friendly interface with menu and dialogs  
- Scrollable table view

---

## 🛠️ Technologies Used

- **Java SE** – Core programming language  
- **Java Swing** – For GUI (windows, tables, dialogs)  
- **MySQL** – Backend database  
- **JDBC** – Java Database Connectivity

---

## 🚀 Getting Started

### 🧩 Prerequisites

Before running the project you need:

✔ Java 8 or higher  
✔ MySQL Server  
✔ MySQL Connector/J (JDBC driver)

---

### 📥 Database Setup

Create a database and table in MySQL:

```sql
CREATE DATABASE java_projet;

USE java_projet;

CREATE TABLE etudiants (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(50),
    prenom VARCHAR(50),
    note1 DOUBLE,
    note2 DOUBLE,
    note3 DOUBLE,
    note4 DOUBLE,
    moyenne DOUBLE
);
