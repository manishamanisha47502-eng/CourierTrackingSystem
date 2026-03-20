CREATE DATABASE courier_db;

USE courier_db;

CREATE TABLE couriers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    tracking_id VARCHAR(50) UNIQUE,
    sender_name VARCHAR(100),
    receiver_name VARCHAR(100),
    status VARCHAR(50),
    current_location VARCHAR(100)
);