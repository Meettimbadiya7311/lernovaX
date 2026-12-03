CREATE DATABASE learnovax_db;
USE learnovax_db;

CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  level VARCHAR(20),
  stream VARCHAR(20),
  exam VARCHAR(30),
  institute VARCHAR(100),
  city VARCHAR(50),
  xp INT DEFAULT 0,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE quiz_results (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT,
  exam_type VARCHAR(30),
  score INT,
  total INT,
  taken_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id)
);