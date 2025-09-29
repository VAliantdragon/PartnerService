-- Enable the UUID generation extension if it's not already enabled.
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- Drop the table to ensure a clean slate.
DROP TABLE IF EXISTS partners CASCADE;

CREATE TABLE partners (
-- Define the ID column as type UUID, set a default value, and make it the primary key.
id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
partner_name VARCHAR(100) NOT NULL,
type VARCHAR(50) NOT NULL CHECK (type IN ('Individual','Corporate')),
email VARCHAR(100) NOT NULL UNIQUE,
mobile VARCHAR(15) NOT NULL,
contact_number VARCHAR(15) NOT NULL,
pan VARCHAR(10) NOT NULL UNIQUE,
gst VARCHAR(15) UNIQUE,
contact_address VARCHAR(255),
date_of_agreement DATE NOT NULL,
created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_partner_name ON partners(partner_name);