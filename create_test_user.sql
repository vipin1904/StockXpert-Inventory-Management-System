-- SQL script to create test user manually
-- Email: vp@gmail
-- Name: vipin
-- Password: 12345678

USE inventory_db;

-- Insert test user if it doesn't exist
INSERT INTO users (name, email, password, role_id)
SELECT 'vipin', 'vp@gmail', '12345678', NULL
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'vp@gmail'
);

SELECT 'Test user created/verified: vipin (vp@gmail / 12345678)' AS Status;

