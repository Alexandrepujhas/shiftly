-- Migration V1: Create base tables for Shiftly Pro
-- Created: 2025-10-03
-- Description: Initial database schema creation

-- Create users table
CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    cpf VARCHAR(11) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    salt VARCHAR(255) NOT NULL,
    active BOOLEAN NOT NULL DEFAULT true,
    email_verified BOOLEAN NOT NULL DEFAULT false,
    last_login TIMESTAMP,
    failed_login_attempts INTEGER NOT NULL DEFAULT 0,
    locked_until TIMESTAMP,
    password_changed_at TIMESTAMP,
    two_factor_enabled BOOLEAN NOT NULL DEFAULT false,
    two_factor_secret VARCHAR(255),
    
    -- Personal Info (embedded)
    phone VARCHAR(20),
    mobile VARCHAR(20),
    address VARCHAR(100),
    city VARCHAR(50),
    state VARCHAR(2),
    zip_code VARCHAR(10),
    country VARCHAR(50),
    mother_name VARCHAR(100),
    father_name VARCHAR(100),
    
    -- Company Info (embedded)
    employee_id VARCHAR(50),
    department VARCHAR(100),
    position VARCHAR(100),
    hire_date DATE,
    contract_type VARCHAR(50),
    work_schedule VARCHAR(100),
    supervisor VARCHAR(100),
    work_location VARCHAR(100),
    salary DECIMAL(10,2),
    benefits TEXT,
    
    -- Base Entity fields
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    version BIGINT NOT NULL DEFAULT 0,
    deleted BOOLEAN NOT NULL DEFAULT false
);

-- Create user_roles table
CREATE TABLE user_roles (
    user_id UUID NOT NULL,
    role VARCHAR(50) NOT NULL,
    PRIMARY KEY (user_id, role),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create punch_records table
CREATE TABLE punch_records (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL,
    punch_date TIMESTAMP NOT NULL,
    punch_type VARCHAR(20) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    location_latitude DECIMAL(10,8),
    location_longitude DECIMAL(11,8),
    location_address VARCHAR(255),
    device_info VARCHAR(255),
    ip_address VARCHAR(45),
    facial_recognition_score DECIMAL(3,2),
    facial_recognition_data TEXT,
    blockchain_hash VARCHAR(64),
    blockchain_transaction_id VARCHAR(100),
    approval_notes VARCHAR(500),
    approved_by UUID,
    approved_at TIMESTAMP,
    rejection_reason VARCHAR(500),
    rejected_by UUID,
    rejected_at TIMESTAMP,
    
    -- Base Entity fields
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_by VARCHAR(255),
    version BIGINT NOT NULL DEFAULT 0,
    deleted BOOLEAN NOT NULL DEFAULT false
);

-- Create indexes for performance
CREATE INDEX idx_user_email ON users(email);
CREATE INDEX idx_user_cpf ON users(cpf);
CREATE INDEX idx_user_active ON users(active);
CREATE INDEX idx_punch_user_date ON punch_records(user_id, punch_date);
CREATE INDEX idx_punch_type ON punch_records(punch_type);
CREATE INDEX idx_punch_status ON punch_records(status);

-- Create flyway_schema_history table (if not exists)
CREATE TABLE IF NOT EXISTS flyway_schema_history (
    installed_rank INTEGER NOT NULL,
    version VARCHAR(50),
    description VARCHAR(200) NOT NULL,
    type VARCHAR(20) NOT NULL,
    script VARCHAR(1000) NOT NULL,
    checksum INTEGER,
    installed_by VARCHAR(100) NOT NULL,
    installed_on TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    execution_time INTEGER NOT NULL,
    success BOOLEAN NOT NULL,
    PRIMARY KEY (installed_rank)
);

-- Insert initial data
INSERT INTO users (id, name, email, cpf, password_hash, salt, active, email_verified) 
VALUES (
    '550e8400-e29b-41d4-a716-446655440000',
    'Admin Sistema',
    'admin@shiftly.com.br',
    '12345678901',
    '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDi', -- password: admin123
    'salt123',
    true,
    true
);

INSERT INTO user_roles (user_id, role) 
VALUES ('550e8400-e29b-41d4-a716-446655440000', 'ADMIN');

