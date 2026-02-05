CREATE TABLE users (
                       id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
                       email VARCHAR(255) NOT NULL UNIQUE,
                       password_hash VARCHAR(255) NOT NULL,
                       first_name VARCHAR(100) NOT NULL,
                       last_name VARCHAR(100) NOT NULL,
                       company_name VARCHAR(255),
                       phone VARCHAR(20),
                       role VARCHAR(50) NOT NULL DEFAULT 'USER',
                       tier VARCHAR(20) NOT NULL DEFAULT 'FREE',
                       email_verified BOOLEAN NOT NULL DEFAULT FALSE,
                       email_verified_at TIMESTAMP,
                       is_active BOOLEAN NOT NULL DEFAULT TRUE,
                       created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                       updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_users_email ON users(email);