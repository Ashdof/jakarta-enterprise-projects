-- V1__create_entity_initial_tables.sql

-- CREATE INITAL TABLES FOR ENTITIES

CREATE TABLE IF NOT EXISTS property_table (
	id UUID PRIMARY KEY,
	property_code VARCHAR(255) NOT NULL,
	property_name VARCHAR(500) NOT NULL,
	property_type VARCHAR(60) NOT NULL,
	property_address VARCHAR(500) NOT NULL,
	country VARCHAR(255) NOT NULL,
	region VARCHAR(255) NOT NULL,
	city VARCHAR(255) NOT NULL,
	total_floors INT DEFAULT 0,
	property_description VARCHAR(1200),
	is_active BOOLEAN DEFAULT true,
	created_by UUID,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by UUID,
	updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	version BIGINT NOT NULL DEFAULT 0
);
