
# 🏦 ATM Simulator System

A Java-based desktop banking application that simulates essential ATM operations using **Java Swing, JDBC, and MySQL**.

The application provides a graphical interface for user registration, authentication, and banking transactions.

---

## 📌 Table of Contents

- [About the Project](#-about-the-project)
- [Features](#-features)
- [Application Screenshots](#-application-screenshots)
- [Technology Stack](#-technology-stack)
- [Project Structure](#-project-structure)
- [Database Design](#-database-design)
- [Application Workflow](#-application-workflow)
- [Installation and Setup](#-installation-and-setup)
- [Key Learning Outcomes](#-key-learning-outcomes)
- [Future Enhancements](#-future-enhancements)
- [Author](#-author)

---

## 📖 About the Project

The **ATM Simulator System** is a desktop-based banking application developed using Java.

It simulates the basic functionality of an ATM machine, allowing users to create accounts, authenticate using their card number and PIN, and perform various banking operations.

The project uses:

- **Java Swing & AWT** for the graphical user interface.
- **JDBC** for database connectivity.
- **MySQL** for storing user details and transaction records.

It demonstrates practical implementation of Object-Oriented Programming, database operations, event handling, and desktop application development.

---

## ✨ Features

### 🔐 User Authentication & Registration

- Three-step user registration process.
- Automatic card number and PIN generation.
- Login using card number and PIN.
- Database-backed user authentication.

### 💳 Banking Operations

| Feature | Description |
|---|---|
| 💰 Deposit | Deposit money into an account. |
| 💸 Cash Withdrawal | Withdraw money from an account. |
| ⚡ Fast Cash | Withdraw predefined amounts instantly. |
| 📊 Balance Enquiry | Check available account balance. |
| 📄 Mini Statement | View recent transaction history. |
| 🔑 PIN Change | Update the existing ATM PIN. |
| 🚪 Exit | Exit the application. |

---

## 📸 Application Screenshots

### 🔐 Login & Registration

| Login Page | Signup Page 1 |
|---|---|
| ![Login](screenshots/Login.png) | ![Signup 1](screenshots/Signup1.png) |

| Signup Page 2 | Signup Page 3 |
|---|---|
| ![Signup 2](screenshots/Signup2.png) | ![Signup 3](screenshots/Signup3.png) |

### 💳 Transaction Menu

![Transaction Menu](screenshots/Transaction.png)

### 🏦 Banking Services

| Deposit | Cash Withdrawal |
|---|---|
| ![Deposit](screenshots/Deposit.png) | ![Withdrawal](screenshots/withdraw.png) |

| Fast Cash | Balance Enquiry |
|---|---|
| ![Fast Cash](screenshots/FastCash.png) | ![Balance Enquiry](screenshots/BalanceEnquiry.png) |

| Mini Statement | PIN Change |
|---|---|
| ![Mini Statement](screenshots/MiniStatement.png) | ![PIN Change](screenshots/PinChange.png) |

> **Note:** Add your actual application screenshots to the `screenshots/` folder using the exact filenames mentioned above.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java | Application development and business logic |
| Java Swing | Desktop graphical user interface |
| Java AWT | GUI components and event handling |
| JDBC | Database connectivity |
| MySQL | Relational database management |
| MySQL Connector/J | JDBC database driver |
| Git | Version control |
| GitHub | Source code hosting |

---

## 📂 Project Structure

```text
ATM-Simulator-System/
│
├── lib/
│   └── mysql-connector-j-26.7.0.jar
│
├── screenshots/
│   ├── Login.png
│   ├── Signup1.png
│   ├── Signup2.png
│   ├── Signup3.png
│   ├── Transaction.png
│   ├── Deposit.png
│   ├── withdraw.png
│   ├── FastCash.png
│   ├── BalanceEnquiry.png
│   ├── MiniStatement.png
│   └── PinChange.png
│
├── src/
│   │
│   ├── Conne/
│   │   └── Conn.java
│   │
│   ├── Icons/
│   │   ├── atm.jpg
│   │   └── logo.jpg
│   │
│   ├── UI/
│   │   ├── Login.java
│   │   ├── Signup1.java
│   │   ├── Signup2.java
│   │   ├── Signup3.java
│   │   └── Transaction.java
│   │
│   └── services/
│       ├── BalanceEnquiry.java
│       ├── Deposit.java
│       ├── FastCash.java
│       ├── MiniStatement.java
│       ├── PinChange.java
│       └── Withdrawl.java
│
├── .gitignore
└── README.md
```

---

## 🗄️ Database Design

**Database Name:** `BankManagementSystem`

The application uses MySQL to store user information, account details, authentication information, and transaction history.

### Database Tables

| Table | Purpose |
|---|---|
| `signup` | Stores personal information. |
| `signup2` | Stores additional personal details. |
| `signup3` | Stores account details and selected services. |
| `login` | Stores card number and PIN information. |
| `Bank` | Stores banking transaction records. |

### Create Database

```sql
CREATE DATABASE BankManagementSystem;

USE BankManagementSystem;
```

> **Note:** Create the required tables according to the SQL queries and column definitions used in the Java source files. A complete database schema script is not currently included.

---

## 🔄 Application Workflow

```text
                  START
                    |
                    v
                LOGIN PAGE
                    |
             +------+------+
             |             |
             v             v
          NEW USER     EXISTING USER
             |             |
             v             v
          SIGNUP          LOGIN
             |             |
             v             |
      GENERATE CARD        |
          & PIN            |
             |             |
             +------+------+
                    |
                    v
             TRANSACTION MENU
                    |
       +------------+-------------+
       |            |             |
       v            v             v
     DEPOSIT     WITHDRAWAL    FAST CASH
       |            |             |
       +------------+-------------+
                    |
          +---------+---------+
          |                   |
          v                   v
    BALANCE ENQUIRY      MINI STATEMENT
          |                   |
          +---------+---------+
                    |
                    v
                 MYSQL DB
```

---

## ⚙️ Installation and Setup

### Prerequisites

- Java Development Kit (JDK 17 or compatible version).
- MySQL Server.
- MySQL Workbench (optional).
- IntelliJ IDEA, Eclipse, or VS Code.
- MySQL Connector/J.

### Step 1: Clone Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
cd ATM-Simulator-System
```

### Step 2: Configure MySQL

1. Start your MySQL server.
2. Create the `BankManagementSystem` database.
3. Create the required database tables.
4. Configure your database URL, username, and password in `Conn.java`.

**Database URL:**

```java
jdbc:mysql://localhost/Database_name
```

> Never upload actual database passwords or sensitive credentials to GitHub.

### Step 3: Configure JDBC Driver

Ensure that MySQL Connector/J is available in your project classpath.

```text
lib/mysql-connector-j-26.7.0.jar
```

### Step 4: Compile the Application

```bash
javac -cp "lib/mysql-connector-j-26.7.0.jar" -d out src/Conne/*.java src/UI/*.java src/services/*.java
```

### Step 5: Run the Application

```bash
java -cp "out;lib/mysql-connector-j-26.7.0.jar" UI.Login
```

> **Note:** The commands above use Windows classpath separators (`;`). On Linux/macOS, use `:` instead. Ensure your source paths and package names match the project.

---

## 🧠 Key Learning Outcomes

- Object-Oriented Programming concepts in Java.
- Desktop application development using Java Swing and AWT.
- Database connectivity using JDBC.
- MySQL database operations and SQL queries.
- Event-driven programming.
- Multi-screen application development.
- Debugging and exception handling.
- Organizing Java source code using packages.
- Version control using Git and GitHub.

---

## 🚀 Future Enhancements

- Implement DAO (Data Access Object) architecture.
- Use `PreparedStatement` consistently.
- Improve database and authentication security.
- Add PDF transaction statement generation.
- Implement stronger input validation.
- Improve GUI design and responsiveness.
- Add automated unit testing using JUnit 5.

---

## 👨‍💻 Author

**Amresh Kumar**

Java Developer | Backend Development Enthusiast

- GitHub: [amreshkumar-dev-09](https://github.com/amreshkumar-dev-09)
- LinkedIn: [Amresh Kumar](https://www.linkedin.com/in/amresh-kumar-7957a231/)

---

⭐ If you find this project interesting, consider giving it a star!

**Built with ❤️ using Java, Java Swing, JDBC, and MySQL.**
