-- ============================================
-- Ocean View Resort - Room Reservation System
-- Database Schema for MySQL
-- Database Name: oceanview
-- ============================================

DROP DATABASE IF EXISTS oceanview;
CREATE DATABASE oceanview;
USE oceanview;

-- ============================================
-- 1. Users Table (Authentication & Staff)
-- ============================================
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    phone VARCHAR(20),
    role ENUM('admin', 'staff') NOT NULL DEFAULT 'staff',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================
-- 2. Room Types Table
-- ============================================
CREATE TABLE room_types (
    type_id INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(50) NOT NULL UNIQUE,
    description TEXT,
    rate_per_night DECIMAL(10, 2) NOT NULL,
    max_capacity INT NOT NULL DEFAULT 2,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================
-- 3. Rooms Table
-- ============================================
CREATE TABLE rooms (
    room_id INT AUTO_INCREMENT PRIMARY KEY,
    room_number VARCHAR(10) NOT NULL UNIQUE,
    type_id INT NOT NULL,
    floor INT NOT NULL DEFAULT 1,
    status ENUM('available', 'occupied', 'maintenance') NOT NULL DEFAULT 'available',
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (type_id) REFERENCES room_types(type_id) ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================
-- 4. Guests Table
-- ============================================
CREATE TABLE guests (
    guest_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    address TEXT NOT NULL,
    contact VARCHAR(20) NOT NULL,
    email VARCHAR(100),
    id_number VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================
-- 5. Reservations Table
-- ============================================
CREATE TABLE reservations (
    reservation_id INT AUTO_INCREMENT PRIMARY KEY,
    reservation_number VARCHAR(20) NOT NULL UNIQUE,
    guest_id INT NOT NULL,
    room_id INT NOT NULL,
    check_in_date DATE NOT NULL,
    check_out_date DATE NOT NULL,
    status ENUM('confirmed', 'checked_in', 'checked_out', 'cancelled') NOT NULL DEFAULT 'confirmed',
    notes TEXT,
    created_by INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (guest_id) REFERENCES guests(guest_id) ON DELETE RESTRICT,
    FOREIGN KEY (room_id) REFERENCES rooms(room_id) ON DELETE RESTRICT,
    FOREIGN KEY (created_by) REFERENCES users(user_id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- ============================================
-- 6. Bills Table
-- ============================================
CREATE TABLE bills (
    bill_id INT AUTO_INCREMENT PRIMARY KEY,
    reservation_id INT NOT NULL UNIQUE,
    total_nights INT NOT NULL,
    rate_per_night DECIMAL(10, 2) NOT NULL,
    room_charges DECIMAL(10, 2) NOT NULL,
    additional_charges DECIMAL(10, 2) DEFAULT 0.00,
    tax_amount DECIMAL(10, 2) DEFAULT 0.00,
    total_amount DECIMAL(10, 2) NOT NULL,
    bill_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status ENUM('pending', 'paid', 'cancelled') NOT NULL DEFAULT 'pending',
    notes TEXT,
    generated_by INT,
    FOREIGN KEY (reservation_id) REFERENCES reservations(reservation_id) ON DELETE RESTRICT,
    FOREIGN KEY (generated_by) REFERENCES users(user_id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- ============================================
-- SEED DATA
-- ============================================

-- Default admin user (password: admin123)
INSERT INTO users (username, password, full_name, email, phone, role) VALUES
('admin', 'admin123', 'System Administrator', 'admin@oceanview.lk', '0912234567', 'admin');

-- Staff users
INSERT INTO users (username, password, full_name, email, phone, role) VALUES
('staff1', 'staff123', 'Kamal Perera', 'kamal@oceanview.lk', '0771234567', 'staff'),
('staff2', 'staff123', 'Nimal Silva', 'nimal@oceanview.lk', '0772345678', 'staff');

-- Room Types
INSERT INTO room_types (type_name, description, rate_per_night, max_capacity) VALUES
('Standard', 'Comfortable room with basic amenities, garden view', 8500.00, 2),
('Deluxe', 'Spacious room with premium amenities, partial ocean view', 15000.00, 2),
('Suite', 'Luxury suite with separate living area, full ocean view', 25000.00, 4),
('Penthouse', 'Premium penthouse with private balcony, panoramic ocean view', 45000.00, 6),
('Family', 'Large family room with extra beds, garden view', 18000.00, 5);

-- Rooms
INSERT INTO rooms (room_number, type_id, floor, status, description) VALUES
('101', 1, 1, 'available', 'Standard room - Ground floor'),
('102', 1, 1, 'available', 'Standard room - Ground floor'),
('103', 1, 1, 'available', 'Standard room - Ground floor'),
('201', 2, 2, 'available', 'Deluxe room - Second floor'),
('202', 2, 2, 'available', 'Deluxe room - Second floor'),
('203', 2, 2, 'available', 'Deluxe room - Second floor'),
('301', 3, 3, 'available', 'Suite - Third floor, Ocean view'),
('302', 3, 3, 'available', 'Suite - Third floor, Ocean view'),
('401', 4, 4, 'available', 'Penthouse - Top floor, Panoramic view'),
('104', 5, 1, 'available', 'Family room - Ground floor');

-- Sample Guests
INSERT INTO guests (name, address, contact, email, id_number) VALUES
('John Smith', '45 Beach Road, Colombo 03', '0771112233', 'john@email.com', '200012345678'),
('Sarah Johnson', '12 Temple Lane, Kandy', '0774445566', 'sarah@email.com', '199987654321'),
('David Fernando', '78 Galle Road, Galle', '0777788990', 'david@email.com', '198856789123');
