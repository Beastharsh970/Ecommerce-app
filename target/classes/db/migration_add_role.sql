-- Migration script to add role column to existing user table
-- Run this script if you have existing users without roles

-- Step 1: Add role column (if not exists)
ALTER TABLE user ADD COLUMN IF NOT EXISTS role VARCHAR(10);

-- Step 2: Set default role for existing users
UPDATE user SET role = 'BUYER' WHERE role IS NULL;

-- Step 3: Make role column NOT NULL
ALTER TABLE user MODIFY COLUMN role VARCHAR(10) NOT NULL;
