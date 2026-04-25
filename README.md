# 📚 Library Management System
### Advanced Java Project — BCS613D | VTU 6th Semester | 2022 Scheme

![Java](https://img.shields.io/badge/Java-25.0.2-orange)
![MySQL](https://img.shields.io/badge/MySQL-9.7.0-blue)
![Tomcat](https://img.shields.io/badge/Tomcat-10.1.54-green)
![License](https://img.shields.io/badge/License-MIT-purple)

---

## 📌 Project Overview

A full-stack **Library Management System** built using Advanced Java concepts covering all 5 modules of the BCS613D syllabus.

The system has **two interfaces**:
- 🖥️ **Desktop App** — Built using Java Swing
- 🌐 **Web App** — Built using Servlets, JSP, deployed on Apache Tomcat

Both connect to a **MySQL database** using JDBC for real-time book management.

---

## 🎯 Modules Covered

| Module | Topic | Used In Project |
|--------|-------|----------------|
| Module 1 | Collections & Framework | ArrayList, List to store and manage books |
| Module 2 | String Handling | trim(), contains(), toLowerCase() for validation & search |
| Module 3 | Swing GUI | JFrame, JTable, JButton, JTextField desktop app |
| Module 4 | Servlets & JSP | HttpServlet, JSP pages, Session Tracking, Cookies |
| Module 5 | JDBC | MySQL connection, PreparedStatement, ResultSet |

---

## 🛠️ Technologies Used

- **Language:** Java (OpenJDK 25)
- **IDE:** VS Code
- **Database:** MySQL 9.7
- **Web Server:** Apache Tomcat 10.1
- **JDBC Driver:** mysql-connector-j-9.7.0.jar
- **Servlet API:** servlet-api.jar (from Tomcat)

---

## 📁 Project Structure

```
Library_System/
├── bin/                          ← Compiled .class files
├── lib/
│   ├── mysql-connector-j-9.7.0.jar
│   └── servlet-api.jar
├── src/
│   ├── Book.java                 ← Module 1: Book model class
│   ├── BookManager.java          ← Module 1+2: Business logic
│   ├── DBConnection.java         ← Module 5: JDBC connection
│   ├── LibrarySwingApp.java      ← Module 3: Swing desktop app
│   └── BookServlet.java          ← Module 4: Servlet
└── WebContent/
    ├── books.jsp                 ← Module 4: JSP web page
    └── WEB-INF/
        ├── web.xml
        ├── classes/
        └── lib/
```

---

## ✅ Prerequisites — Install These First

| Tool | Download Link | Version |
|------|--------------|---------|
| Java JDK | https://adoptium.net | 17 or above |
| MySQL Server | https://dev.mysql.com/downloads/mysql/ | 8.0 or above |
| Apache Tomcat | https://tomcat.apache.org/download-10.cgi | 10.1 |
| VS Code | https://code.visualstudio.com | Latest |
| MySQL Connector/J | https://dev.mysql.com/downloads/connector/j/ | 9.x |

### VS Code Extensions to Install:
- **Extension Pack for Java** (by Microsoft)

---

## 🗄️ Database Setup

Open **MySQL Command Line** or **MySQL Workbench** and run:

```sql
CREATE DATABASE library_db;

USE library_db;

CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    author VARCHAR(100),
    price DOUBLE
);

-- Optional: Insert sample data
INSERT INTO books VALUES (null, 'Java Programming', 'Herbert Schildt', 450.00);
INSERT INTO books VALUES (null, 'Data Structures', 'Narasimha Karumanchi', 350.00);
```

---

## ⚙️ Project Setup

### Step 1 — Clone the Repository
```bash
git clone https://github.com/YourUsername/Library-Management-System.git
cd Library-Management-System
```

### Step 2 — Add Required JAR Files

You need to add 2 JAR files to the `lib/` folder manually:

**1. MySQL Connector JAR:**
- Download from: https://dev.mysql.com/downloads/connector/j/
- Select **Platform Independent** → Download ZIP
- Extract and copy `mysql-connector-j-x.x.x.jar` → paste into `lib/` folder

**2. Servlet API JAR:**
- Go to your Tomcat installation folder
- Copy from: `C:\Program Files\Apache Software Foundation\Tomcat 10.1\lib\servlet-api.jar`
- Paste into `lib/` folder

### Step 3 — Update Database Password

Open `src/DBConnection.java` and update your MySQL password:
```java
private static final String PASSWORD = "your_mysql_password_here";
```

Also open `WebContent/books.jsp` and update:
```java
conn = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/library_db", "root", "your_mysql_password_here");
```

### Step 4 — Compile the Project

Open VS Code terminal and run:
```bash
javac -cp "lib/mysql-connector-j-9.7.0.jar;lib/servlet-api.jar" -d bin src/*.java
```

> ⚠️ On **Mac/Linux**, replace `;` with `:` in the classpath

---

## 🚀 How to Run

### 🖥️ Run Desktop App (Swing)

```bash
java -cp "bin;lib/mysql-connector-j-9.7.0.jar" LibrarySwingApp
```

> ⚠️ On **Mac/Linux**:
```bash
java -cp "bin:lib/mysql-connector-j-9.7.0.jar" LibrarySwingApp
```

---

### 🌐 Run Web App (Servlet + JSP)

**Step 1 — Deploy to Tomcat:**

Copy these files to Tomcat:
```bash
# Create app folder in Tomcat webapps
mkdir "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\LibrarySystem"
mkdir "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\LibrarySystem\WEB-INF"
mkdir "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\LibrarySystem\WEB-INF\classes"
mkdir "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\LibrarySystem\WEB-INF\lib"

# Copy files
copy bin\*.class "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\LibrarySystem\WEB-INF\classes\"
copy lib\mysql-connector-j-9.7.0.jar "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\LibrarySystem\WEB-INF\lib\"
copy WebContent\books.jsp "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\LibrarySystem\"
copy WebContent\WEB-INF\web.xml "C:\Program Files\Apache Software Foundation\Tomcat 10.1\webapps\LibrarySystem\WEB-INF\"
```

**Step 2 — Start Tomcat:**
- Search **"Configure Tomcat"** in Windows
- Right click → **Run as Administrator**
- Click **Start**

**Step 3 — Open in browser:**
```
http://localhost:8080/LibrarySystem/books
```

---

## 💡 Quick Run Cheat Sheet

| Task | Command |
|------|---------|
| Compile | `javac -cp "lib/mysql-connector-j-9.7.0.jar;lib/servlet-api.jar" -d bin src/*.java` |
| Run Desktop App | `java -cp "bin;lib/mysql-connector-j-9.7.0.jar" LibrarySwingApp` |
| Open Web App | `http://localhost:8080/LibrarySystem/books` |
| Start Tomcat | Configure Tomcat → Run as Admin → Start |

---

## ✨ Features

### Desktop App (Swing)
- ➕ Add new book (title, author, price)
- 📋 View all books in a table
- 🔍 Search books by keyword
- 🗑️ Delete selected book
- ✅ Real-time database refresh

### Web App (Servlet + JSP)
- ➕ Add book via web form
- 📋 View all books in styled table
- 🔍 Search by title or author
- 🗑️ Delete book with confirmation
- 🕒 Session tracking (last visited time)
- 🍪 Cookie-based visitor tracking

---

## 👥 Team Members

| Name | USN |
|------|-----|
| Deekshitha R | XXXXXX |
| (Add your teammates) | XXXXXX |

---

## 📄 License

This project is for educational purposes — VTU Advanced Java (BCS613D) 6th Semester.

---

> 💬 For any issues, contact the repository owner or raise a GitHub Issue.
