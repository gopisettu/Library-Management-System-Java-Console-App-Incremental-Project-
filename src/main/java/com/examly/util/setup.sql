-- Day 12: SQL script to set up the database and book table
-- Run this manually in MySQL terminal:
--   mysql -u root --protocol=tcp -p
--   password: examly

-- Create and select database
CREATE DATABASE IF NOT EXISTS appdb;
USE appdb;

-- Create book table
CREATE TABLE IF NOT EXISTS book (
    book_id      INT          PRIMARY KEY AUTO_INCREMENT,
    library_name VARCHAR(100),
    author       VARCHAR(50),
    total_books  INT,
    titles       VARCHAR(255)
);

-- Verify creation
DESCRIBE book;
