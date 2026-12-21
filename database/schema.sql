-- Digital Printing Order and Costing System
-- Database schema for MySQL/MariaDB through XAMPP.
-- Programmer note: run this file first before implementing/testing real JDBC repository methods.

CREATE DATABASE IF NOT EXISTS printing_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE printing_db;

-- Owner/admin and staff accounts.
-- No default password is inserted here because passwords should be BCrypt-hashed
-- by the Java service layer before saving.
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(10) NOT NULL, -- ADMIN or STAFF
    is_archived TINYINT(1) NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Customer records.
CREATE TABLE IF NOT EXISTS customers (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    contact_number VARCHAR(30) NOT NULL,
    is_archived TINYINT(1) NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Printing service options, prices, and estimated costs.
CREATE TABLE IF NOT EXISTS service_items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(80) NOT NULL,
    print_type VARCHAR(80) NOT NULL,
    size VARCHAR(50) NOT NULL,
    material VARCHAR(80) NOT NULL,
    unit_price DECIMAL(10, 2) NOT NULL,
    unit_cost DECIMAL(10, 2) NOT NULL,
    is_archived TINYINT(1) NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY uq_service_item (item_name, print_type, size, material)
);

-- Sample prices/costs from the project proposal.
-- These are only samples and may be changed by the owner/admin.
INSERT IGNORE INTO service_items
    (item_name, print_type, size, material, unit_price, unit_cost)
VALUES
    ('T-Shirt', 'DTF', 'Large', 'Cotton', 200.00, 130.00),
    ('Mug', 'Sublimation', '11oz', 'Ceramic', 150.00, 90.00),
    ('Sticker', 'Print & Cut', '2x2 in', 'Vinyl', 3.00, 1.50);

-- Customer printing orders.
CREATE TABLE IF NOT EXISTS print_orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    customer_id INT NOT NULL,
    service_item_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10, 2) NOT NULL,
    unit_cost DECIMAL(10, 2) NOT NULL,
    total_amount DECIMAL(12, 2) NOT NULL,
    balance DECIMAL(12, 2) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING', -- PENDING, PRINTING, READY, CLAIMED
    is_archived TINYINT(1) NOT NULL DEFAULT 0,
    order_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_print_orders_customer
        FOREIGN KEY (customer_id) REFERENCES customers(id),
    CONSTRAINT fk_print_orders_service_item
        FOREIGN KEY (service_item_id) REFERENCES service_items(id)
);

-- Payment history for orders.
CREATE TABLE IF NOT EXISTS payments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    print_order_id INT NOT NULL,
    amount DECIMAL(12, 2) NOT NULL,
    payment_type VARCHAR(30) NOT NULL, -- DOWN_PAYMENT, BALANCE_PAYMENT, FULL_PAYMENT
    payment_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_payments_print_order
        FOREIGN KEY (print_order_id) REFERENCES print_orders(id)
        ON DELETE CASCADE
);

-- Helpful indexes for searching and reporting.
-- IF NOT EXISTS works with XAMPP's MariaDB and makes the script safer to rerun.
CREATE INDEX IF NOT EXISTS idx_customers_name ON customers(name);
CREATE INDEX IF NOT EXISTS idx_print_orders_status ON print_orders(status);
CREATE INDEX IF NOT EXISTS idx_print_orders_date ON print_orders(order_date);
CREATE INDEX IF NOT EXISTS idx_payments_order ON payments(print_order_id);
