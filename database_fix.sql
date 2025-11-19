-- Quick fix: Drop and recreate users table with new schema
-- WARNING: This will DELETE all existing user data!

USE inventory_db;

-- Drop existing users table (this will also drop products due to foreign key)
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS users;

-- Recreate users table with new schema
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role_id INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

-- Recreate products table
CREATE TABLE products (
    id VARCHAR(36) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DOUBLE NOT NULL,
    quantity INT NOT NULL,
    user_id INT NOT NULL,
    category_id INT,
    supplier_id INT,
    low_stock_threshold INT DEFAULT 10,
    alert_enabled BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(id),
    FOREIGN KEY (category_id) REFERENCES categories(id),
    FOREIGN KEY (supplier_id) REFERENCES suppliers(id)
);

SELECT 'Users and Products tables recreated with new schema!' AS Status;

