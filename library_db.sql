CREATE DATABASE IF NOT EXISTS college_db;
USE college_db;
CREATE TABLE IF NOT EXISTS books (bookId INT PRIMARY KEY, bookName VARCHAR(100), author VARCHAR(100), availableCopies INT);
CREATE TABLE IF NOT EXISTS members (memberId INT PRIMARY KEY, memberName VARCHAR(100), memberType VARCHAR(30));
CREATE TABLE IF NOT EXISTS issued_books (issueId INT AUTO_INCREMENT PRIMARY KEY, memberId INT, bookId INT, FOREIGN KEY(memberId) REFERENCES members(memberId), FOREIGN KEY(bookId) REFERENCES books(bookId));
