-- Shiftly Pro - Initial Database Schema
-- Version: 1.0.0

-- Create Users Table
CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL DEFAULT 'USER',
    active BOOLEAN NOT NULL DEFAULT true,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Create Timesheet Records Table
CREATE TABLE IF NOT EXISTS timesheet_records (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL REFERENCES users(id),
    punch_type VARCHAR(50) NOT NULL,
    punch_time TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    latitude DECIMAL(10, 8),
    longitude DECIMAL(11, 8),
    status VARCHAR(50) NOT NULL DEFAULT 'APPROVED',
    notes TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Create indexes for better performance
CREATE INDEX IF NOT EXISTS idx_users_email ON users(email);
CREATE INDEX IF NOT EXISTS idx_timesheet_user_id ON timesheet_records(user_id);
CREATE INDEX IF NOT EXISTS idx_timesheet_punch_time ON timesheet_records(punch_time);

-- Insert default admin user (password: admin123)
INSERT INTO users (email, name, password, role) 
VALUES (
    'admin@shiftly.com', 
    'Administrador', 
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',  -- bcrypt hash for 'admin123'
    'ADMIN'
) ON CONFLICT (email) DO NOTHING;

-- Insert default user for testing
INSERT INTO users (email, name, password, role) 
VALUES (
    'user@shiftly.com', 
    'Usuário Teste', 
    '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy',  -- bcrypt hash for 'admin123'
    'USER'
) ON CONFLICT (email) DO NOTHING;

COMMENT ON TABLE users IS 'Tabela de usuários do sistema';
COMMENT ON TABLE timesheet_records IS 'Tabela de registros de ponto';






