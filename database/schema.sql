CREATE DATABASE IF NOT EXISTS student_management;
USE student_management;

CREATE TABLE IF NOT EXISTS students (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    date_of_birth DATE,
    admission_date DATE,
    class_name VARCHAR(50),
    section VARCHAR(20),
    roll_no VARCHAR(30),
    total_fee DECIMAL(10,2) DEFAULT 0
);
