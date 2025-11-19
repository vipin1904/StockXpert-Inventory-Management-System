-- Manual script to create test user if automatic creation fails
-- Run this in MySQL if you see "failed to create default user" error

USE inventory_db;

-- First, make sure the users table exists with correct schema
-- If you get errors, run database_fix.sql first

-- Create the test user
INSERT INTO users (name, email, password, role_id)
VALUES ('vipin', 'vp@gmail', '12345678', NULL)
ON DUPLICATE KEY UPDATE name='vipin', password='12345678';

-- Verify the user was created
SELECT id, name, email, created_at 
FROM users 
WHERE email = 'vp@gmail';

SELECT 'Test user ready! Login with: vp@gmail / 12345678' AS Status;

