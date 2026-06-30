# 📚 Library Management System

A **Java console-based Library Management System** built using **JDBC** and **MySQL**. This project demonstrates Object-Oriented Programming (OOP), CRUD operations, database connectivity, and transaction management for managing books and users in a library.

---

## 📌 Project Overview

The Library Management System is designed to simplify library operations by allowing librarians to manage books, users, and book transactions efficiently.

The application connects to a **MySQL database** using **JDBC**, where all records are stored and managed.

---

## ✨ Features

### 📖 Book Management
- Add new books
- View all books
- Search books by ID
- Update book details
- Delete books
- Check book availability

### 👤 User Management
- Register new users
- View all users
- Search users
- Update user information
- Delete users

### 🔄 Transaction Management
- Borrow books
- Return books
- Update book availability automatically
- Store borrowing history

---

## 🛠 Technologies Used

- Java
- JDBC
- MySQL
- SQL
- Object-Oriented Programming (OOP)
- VS Code

---

## 📂 Project Structure

```
LibraryManagementSystem/
│
├── src/
│   ├── DBConnection.java
│   ├── Book.java
│   ├── User.java
│   ├── Transaction.java
│   ├── BookDAO.java
│   ├── UserDAO.java
│   ├── TransactionDAO.java
│   └── LibraryManagement.java
│
├── library.sql
├── .gitignore
└── README.md
```

---

## ⚙ Requirements

- Java JDK 17 or later
- MySQL Server
- MySQL Connector/J
- VS Code / IntelliJ IDEA / Eclipse

---

## 🚀 Installation

### 1. Clone the repository

```bash
git clone https://github.com/merajansari2305/LibraryManagementSystem.git
```

Move into the project directory:

```bash
cd LibraryManagementSystem
```

---

### 2. Create the Database

Open MySQL Workbench and execute:

```sql
SOURCE library.sql;
```

or simply run the `library.sql` file.

---

### 3. Configure Database Connection

Update the database credentials in `DBConnection.java`.

```java
private static final String URL = "jdbc:mysql://localhost:3306/library_db";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

---

### 4. Add MySQL JDBC Driver

Download **MySQL Connector/J** and add it to your project's build path.

---

### 5. Compile the Project

```bash
javac src/*.java
```

---

### 6. Run the Application

```bash
java -cp src LibraryManagement
```

---

## 💻 Sample Menu

```
=========================================
      LIBRARY MANAGEMENT SYSTEM
=========================================

1. Add Book
2. View Books
3. Update Book
4. Delete Book
5. Register User
6. View Users
7. Borrow Book
8. Return Book
9. View Transactions
10. Exit
```

---

## 🗄 Database Tables

### Books

| Column | Type |
|---------|------|
| id | INT |
| title | VARCHAR |
| author | VARCHAR |
| available | BOOLEAN |

---

### Users

| Column | Type |
|---------|------|
| id | INT |
| name | VARCHAR |
| email | VARCHAR |

---

### Transactions

| Column | Type |
|---------|------|
| id | INT |
| book_id | INT |
| user_id | INT |
| issue_date | DATE |
| return_date | DATE |

---

## 📚 Java Concepts Used

- Classes & Objects
- Encapsulation
- Constructors
- JDBC
- SQL CRUD Operations
- PreparedStatement
- Exception Handling
- Collections
- Database Connectivity

---

## 📸 Screenshots

Create a folder named **screenshots** and add:

```
screenshots/
│
├── main-menu.png
├── books-table.png
├── users-table.png
├── borrow-book.png
├── return-book.png
└── transactions.png
```

---

## 🔮 Future Enhancements

- Login Authentication
- Book Reservation
- Fine Calculation
- Search by Author
- Search by Title
- GUI using Java Swing
- JavaFX Version
- PDF Report Generation
- Barcode Scanner Integration

---

## 🎯 Learning Outcomes

This project demonstrates:

- Java OOP
- JDBC Programming
- MySQL Database Connectivity
- CRUD Operations
- SQL Transactions
- Exception Handling
- DAO (Data Access Object) Pattern

---

## 👨‍💻 Author

**Meraj Ansari**

Computer Science Student

Java Developer | Web Developer

GitHub: https://github.com/merajansari2305

---

## ⭐ Support

If you found this project useful, consider giving it a **⭐ Star** on GitHub.

---

## 📄 License

This project is developed for educational purposes and as part of the **Codveda Java Development Internship**.