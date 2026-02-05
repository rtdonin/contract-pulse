CREATE TABLE naics_codes (
                             code VARCHAR(10) PRIMARY KEY,
                             title VARCHAR(255) NOT NULL,
                             description TEXT,
                             sector VARCHAR(100)
);

CREATE TABLE set_aside_types (
                                 code VARCHAR(20) PRIMARY KEY,
                                 name VARCHAR(100) NOT NULL,
                                 description TEXT
);

CREATE TABLE agencies (
                          code VARCHAR(50) PRIMARY KEY,
                          name VARCHAR(255) NOT NULL,
                          parent_code VARCHAR(50) REFERENCES agencies(code),
                          level INTEGER NOT NULL DEFAULT 1
);

CREATE INDEX idx_agencies_parent_code ON agencies(parent_code);