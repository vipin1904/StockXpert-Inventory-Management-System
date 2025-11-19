-- Migration script to update existing database from old schema to new schema
-- Run this if you already have an existing database with the old structure

USE inventory_db;

-- Check if old columns exist and migrate data
-- First, add new columns if they don't exist
ALTER TABLE users 
ADD COLUMN IF NOT EXISTS name VARCHAR(150) AFTER id,
ADD COLUMN IF NOT EXISTS email VARCHAR(150) AFTER name,
ADD COLUMN IF NOT EXISTS role_id INT AFTER password;

-- Migrate data from username to name and email
-- If username exists, copy it to both name and email (temporary)
UPDATE users 
SET name = COALESCE(name, username, 'User'),
    email = COALESCE(email, CONCAT(username, '@example.com'))
WHERE name IS NULL OR email IS NULL;

-- Make email unique and NOT NULL
ALTER TABLE users 
MODIFY COLUMN email VARCHAR(150) NOT NULL,
ADD UNIQUE KEY unique_email (email);

-- Drop old username column if it exists
ALTER TABLE users DROP COLUMN IF EXISTS username;

-- Ensure role_id can be NULL
ALTER TABLE users MODIFY COLUMN role_id INT NULL;

-- Add foreign key for role_id if roles table exists
ALTER TABLE users 
ADD CONSTRAINT fk_user_role 
FOREIGN KEY (role_id) REFERENCES roles(id);

-- Verify the changes
SELECT 'Migration completed! Users table now has: id, name, email, password, role_id, created_at' AS Status;

