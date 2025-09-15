
-- Create database (if not exists)
CREATE DATABASE IF NOT EXISTS car_rental_system;
USE car_rental_system;

-- Cars table
CREATE TABLE IF NOT EXISTS cars (
  id INT AUTO_INCREMENT PRIMARY KEY,
  brand VARCHAR(100) NOT NULL,
  model VARCHAR(100) NOT NULL,
  reg_no VARCHAR(50) NOT NULL,
  rent_per_day DOUBLE NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE'
);

-- Customer table
CREATE TABLE IF NOT EXISTS customer (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  phone VARCHAR(20),
  email VARCHAR(120) UNIQUE NOT NULL,
  password VARCHAR(120) NOT NULL
);

-- Booking table
CREATE TABLE IF NOT EXISTS booking (
  id INT AUTO_INCREMENT PRIMARY KEY,
  customer_id INT NOT NULL,
  car_id INT NOT NULL,
  start_date DATE NOT NULL,
  end_date DATE NOT NULL,
  total_price DOUBLE NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'BOOKED',
  FOREIGN KEY (customer_id) REFERENCES customer(id) ON DELETE CASCADE,
  FOREIGN KEY (car_id) REFERENCES cars(id) ON DELETE CASCADE
);
