# 🏨 Ocean View Resort — Database Setup Script

## Instructions

Run this script in your MySQL client to create the `oceanview` database with all tables, stored procedures, triggers, and sample data.

```bash
mysql -u root -p < DB.sql
```

Or copy and paste the SQL below into MySQL Workbench / phpMyAdmin.

---

## Complete SQL Script

```sql
-- ============================================
-- Ocean View Resort - Room Reservation System
-- Database Schema for MySQL
-- Database Name: oceanview
-- ============================================

CREATE DATABASE IF NOT EXISTS oceanview;
USE oceanview;

-- ============================================
-- 1. Users Table (Authentication & Staff)
-- ============================================
CREATE TABLE IF NOT EXISTS users (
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
CREATE TABLE IF NOT EXISTS room_types (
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
CREATE TABLE IF NOT EXISTS rooms (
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
CREATE TABLE IF NOT EXISTS guests (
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
CREATE TABLE IF NOT EXISTS reservations (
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
CREATE TABLE IF NOT EXISTS bills (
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
-- STORED PROCEDURES
-- ============================================

-- Procedure to generate reservation number
DELIMITER //
CREATE PROCEDURE generate_reservation_number(OUT res_number VARCHAR(20))
BEGIN
    DECLARE next_id INT;
    SELECT IFNULL(MAX(reservation_id), 0) + 1 INTO next_id FROM reservations;
    SET res_number = CONCAT('RES', LPAD(next_id, 5, '0'));
END //
DELIMITER ;

-- Procedure to calculate and insert bill
DELIMITER //
CREATE PROCEDURE calculate_bill(
    IN p_reservation_id INT,
    IN p_additional_charges DECIMAL(10,2),
    IN p_generated_by INT
)
BEGIN
    DECLARE v_nights INT;
    DECLARE v_rate DECIMAL(10,2);
    DECLARE v_room_charges DECIMAL(10,2);
    DECLARE v_tax DECIMAL(10,2);
    DECLARE v_total DECIMAL(10,2);

    SELECT DATEDIFF(r.check_out_date, r.check_in_date), rt.rate_per_night
    INTO v_nights, v_rate
    FROM reservations r
    JOIN rooms rm ON r.room_id = rm.room_id
    JOIN room_types rt ON rm.type_id = rt.type_id
    WHERE r.reservation_id = p_reservation_id;

    IF v_nights <= 0 THEN SET v_nights = 1; END IF;

    SET v_room_charges = v_nights * v_rate;
    SET v_tax = (v_room_charges + p_additional_charges) * 0.10;
    SET v_total = v_room_charges + p_additional_charges + v_tax;

    INSERT INTO bills (reservation_id, total_nights, rate_per_night, room_charges,
                       additional_charges, tax_amount, total_amount, generated_by)
    VALUES (p_reservation_id, v_nights, v_rate, v_room_charges,
            p_additional_charges, v_tax, v_total, p_generated_by);
END //
DELIMITER ;

-- ============================================
-- TRIGGERS
-- ============================================

-- Trigger: Update room status on reservation status change
DELIMITER //
CREATE TRIGGER trg_reservation_status_change
AFTER UPDATE ON reservations
FOR EACH ROW
BEGIN
    IF NEW.status = 'checked_in' AND OLD.status != 'checked_in' THEN
        UPDATE rooms SET status = 'occupied' WHERE room_id = NEW.room_id;
    END IF;
    IF NEW.status = 'checked_out' AND OLD.status != 'checked_out' THEN
        UPDATE rooms SET status = 'available' WHERE room_id = NEW.room_id;
    END IF;
    IF NEW.status = 'cancelled' AND OLD.status != 'cancelled' THEN
        UPDATE rooms SET status = 'available' WHERE room_id = NEW.room_id;
    END IF;
END //
DELIMITER ;

-- ============================================
-- SEED DATA
-- ============================================

-- Default admin user (password: admin123)
INSERT INTO users (username, password, full_name, email, phone, role) VALUES
('admin', 'admin123', 'System Administrator', 'admin@oceanview.lk', '0912234567', 'admin');

-- Staff users (password: staff123)
INSERT INTO users (username, password, full_name, email, phone, role) VALUES
('staff1', 'staff123', 'Kamal Perera', 'kamal@oceanview.lk', '0771234567', 'staff'),
('staff2', 'staff123', 'Nimal Silva', 'nimal@oceanview.lk', '0772345678', 'staff');

-- Room Types with Rates (in LKR)
INSERT INTO room_types (type_name, description, rate_per_night, max_capacity) VALUES
('Standard', 'Comfortable room with basic amenities, garden view', 8500.00, 2),
('Deluxe', 'Spacious room with premium amenities, partial ocean view', 15000.00, 2),
('Suite', 'Luxury suite with separate living area, full ocean view', 25000.00, 4),
('Penthouse', 'Premium penthouse with private balcony, panoramic ocean view', 45000.00, 6),
('Family', 'Large family room with extra beds, garden view', 18000.00, 5);

-- Hotel Rooms (10 rooms across 4 floors)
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
```

---

## Default Login Credentials

| Username | Password | Role |
|----------|----------|------|
| admin    | admin123 | Admin |
| staff1   | staff123 | Staff |
| staff2   | staff123 | Staff |

## Room Types & Rates

| Room Type  | Rate/Night (LKR) | Capacity |
|-----------|-------------------|----------|
| Standard  | Rs. 8,500         | 2 guests |
| Deluxe    | Rs. 15,000        | 2 guests |
| Suite     | Rs. 25,000        | 4 guests |
| Penthouse | Rs. 45,000        | 6 guests |
| Family    | Rs. 18,000        | 5 guests |

## Database Features

- **6 Tables**: users, room_types, rooms, guests, reservations, bills
- **2 Stored Procedures**: `generate_reservation_number`, `calculate_bill`
- **1 Trigger**: `trg_reservation_status_change` — auto-updates room status on check-in/check-out/cancel
- **Foreign Keys**: Referential integrity with ON DELETE RESTRICT/SET NULL
- **InnoDB Engine**: Transaction support
- **ENUM Types**: Enforce valid status values
- **Timestamps**: Auto-track created_at and updated_at

