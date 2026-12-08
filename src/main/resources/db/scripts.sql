-- users table
CREATE TABLE users (
       userid INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
       username VARCHAR(30) NOT NULL UNIQUE,
       hash_password VARCHAR(255) NOT NULL,
       login_time DATETIME DEFAULT CURRENT_TIMESTAMP,
       isActive BOOLEAN DEFAULT FALSE,
       isDeleted BOOLEAN DEFAULT FALSE
);