-- Create database
CREATE DATABASE IF NOT EXISTS employee_system;
USE employee_system;

-- Table for Departments
CREATE TABLE IF NOT EXISTS department (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

-- Table for Employees (and HR/Admin)
CREATE TABLE IF NOT EXISTS employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(10) NOT NULL, -- 'a' for admin, 'e' for employee
    username VARCHAR(255) NOT NULL UNIQUE,
    dept_id INT,
    hourly_rate DOUBLE,
    deduction INT,
    FOREIGN KEY (dept_id) REFERENCES department(id) ON DELETE SET NULL
);

-- Table for Attendance records
CREATE TABLE IF NOT EXISTS attendance (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employee_id INT NOT NULL,
    check_in DATETIME NOT NULL,
    check_out DATETIME,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE
);

-- Table for Leave Requests
CREATE TABLE IF NOT EXISTS leave_requests (
    id INT AUTO_INCREMENT PRIMARY KEY,
    employee_id INT NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    reason VARCHAR(500),
    status VARCHAR(50) NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE
);

-- Insert Default Admin
INSERT IGNORE INTO employees (name, password, role, username, dept_id, hourly_rate, deduction)
VALUES ('System Admin', 'admin', 'a', 'admin', NULL, 0, 0);
