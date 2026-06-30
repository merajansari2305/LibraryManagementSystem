-- ==========================================
-- Library Management System Database
-- ==========================================

-- Drop database if it already exists
DROP DATABASE IF EXISTS library_db;

-- Create Database
CREATE DATABASE library_db;

-- Select Database
USE library_db;

-- ==========================================
-- BOOKS TABLE
-- ==========================================

CREATE TABLE books (

    id INT AUTO_INCREMENT PRIMARY KEY,

    title VARCHAR(150) NOT NULL,

    author VARCHAR(100) NOT NULL,

    available BOOLEAN DEFAULT TRUE

);

-- ==========================================
-- USERS TABLE
-- ==========================================

CREATE TABLE users (

    id INT AUTO_INCREMENT PRIMARY KEY,

    name VARCHAR(100) NOT NULL,

    email VARCHAR(100) UNIQUE NOT NULL

);

-- ==========================================
-- TRANSACTIONS TABLE
-- ==========================================

CREATE TABLE transactions (

    id INT AUTO_INCREMENT PRIMARY KEY,

    book_id INT NOT NULL,

    user_id INT NOT NULL,

    issue_date DATE NOT NULL,

    return_date DATE,

    CONSTRAINT fk_book
        FOREIGN KEY(book_id)
        REFERENCES books(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE,

    CONSTRAINT fk_user
        FOREIGN KEY(user_id)
        REFERENCES users(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE

);

-- ==========================================
-- SAMPLE BOOKS
-- ==========================================

INSERT INTO books(title, author, available)
VALUES
('Java Programming', 'James Gosling', TRUE),

('Effective Java', 'Joshua Bloch', TRUE),

('Clean Code', 'Robert C. Martin', TRUE),

('Head First Java', 'Kathy Sierra', TRUE),

('Database System Concepts', 'Abraham Silberschatz', TRUE),

('Operating System Concepts', 'Abraham Silberschatz', TRUE),

('Computer Networks', 'Andrew S. Tanenbaum', TRUE),

('Data Structures and Algorithms', 'Mark Allen Weiss', TRUE),

('Introduction to Algorithms', 'Thomas H. Cormen', TRUE),

('Spring in Action', 'Craig Walls', TRUE);

-- ==========================================
-- SAMPLE USERS
-- ==========================================

INSERT INTO users(name, email)
VALUES

('Meraj Ansari', 'meraj@gmail.com'),

('Rahul Kumar', 'rahul@gmail.com'),

('Aman Singh', 'aman@gmail.com'),

('Priya Sharma', 'priya@gmail.com'),

('Neha Kumari', 'neha@gmail.com');

-- ==========================================
-- SAMPLE TRANSACTIONS
-- ==========================================

INSERT INTO transactions(book_id, user_id, issue_date, return_date)
VALUES

(1,1,'2026-06-01','2026-06-10'),

(2,2,'2026-06-05',NULL),

(3,3,'2026-06-15','2026-06-20');

-- ==========================================
-- UPDATE BOOK AVAILABILITY
-- ==========================================

UPDATE books
SET available = FALSE
WHERE id = 2;

-- ==========================================
-- VIEW BOOKS
-- ==========================================

SELECT * FROM books;

-- ==========================================
-- VIEW USERS
-- ==========================================

SELECT * FROM users;

-- ==========================================
-- VIEW TRANSACTIONS
-- ==========================================

SELECT
    t.id AS Transaction_ID,
    b.title AS Book_Name,
    u.name AS User_Name,
    t.issue_date,
    t.return_date
FROM transactions t
JOIN books b
ON t.book_id = b.id
JOIN users u
ON t.user_id = u.id;

-- ==========================================
-- END OF SCRIPT
-- ==========================================