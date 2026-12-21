-- V1__create_entity_initial_tables.sql

-- CREATE TABLE FOR PROPERTY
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
	property_description TEXT,
	is_active BOOLEAN DEFAULT true,
	created_by UUID,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by UUID,
	updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	version BIGINT NOT NULL DEFAULT 0
);

-- CREATE TABLE FOR APARTMENT UNIT
CREATE TABLE IF NOT EXISTS apartment_unit_table (
	id UUID PRIMARY KEY,
	property_id UUID NOT NULL,
	unit_number VARCHAR(255) NOT NULL,
	unit_type VARCHAR(120) NOT NULL,
	floor_number INT NOT NULL,
	bedroom_count INT NOT NULL,
	bathroom_count INT NOT NULL,
	floor_area NUMERIC NOT NULL,
	monthly_rent NUMERIC NOT NULL,
	unit_status VARCHAR(120) NOT NULL,
	description TEXT,
	is_active BOOLEAN DEFAULT true,
	created_by UUID,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by UUID,
	updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	version BIGINT NOT NULL DEFAULT 0,
	FOREIGN KEY (property_id) REFERENCES property_table(id) ON DELETE RESTRICT
);

-- CREATE TABLE FOR USER ACCOUNT
CREATE TABLE IF NOT EXISTS user_account_table (
	id UUID PRIMARY KEY,
	last_name VARCHAR(255) NOT NULL,
	first_name VARCHAR(255) NOT NULL,
	email_address VARCHAR(255) NOT NULL,
	phone_number VARCHAR(255) NOT NULL,
	password VARCHAR(120) NOT NULL,
	account_status VARCHAR(120) NOT NULL,
	user_role VARCHAR(120) NOT NULL,
	last_logged_in TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	is_active BOOLEAN DEFAULT true,
	created_by UUID,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by UUID,
	updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	version BIGINT NOT NULL DEFAULT 0
);

-- CREATE TABLE FOR TENANT
CREATE TABLE IF NOT EXISTS tenant_table (
	id UUID PRIMARY KEY,
	last_name VARCHAR(255) NOT NULL,
	first_name VARCHAR(255) NOT NULL,
	email_address VARCHAR(255) NOT NULL,
	phone_number VARCHAR(255) NOT NULL,
	tenant_identity_type VARCHAR(120) NOT NULL,
	identity_number VARCHAR(255) NOT NULL,
	emergency_person_name VARCHAR(500) NOT NULL,
	emergency_person_contact VARCHAR(255) NOT NULL,
	tenant_status VARCHAR(120) NOT NULL,
	is_active BOOLEAN DEFAULT true,
	created_by UUID,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by UUID,
	updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	version BIGINT NOT NULL DEFAULT 0
);

-- CREATE TABLE FOR LEASE ENTITY
CREATE TABLE IF NOT EXISTS lease_table (
	id UUID PRIMARY KEY,
	tenant_id UUID NOT NULL,
	apartment_unit_id UUID NOT NULL,
	number VARCHAR(255) NOT NULL,
	start_date DATE NOT NULL,
	end_date DATE NOT NULL,
	security_deposit NUMERIC NOT NULL,
	payment_due_day INT NOT NULL,
	lease_status VARCHAR(120) NOT NULL,
	termination_date DATE,
	termination_reason TEXT,
	is_active BOOLEAN DEFAULT true,
	created_by UUID,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by UUID,
	updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	version BIGINT NOT NULL DEFAULT 0,
	FOREIGN KEY (tenant_id) REFERENCES tenant_table(id) ON DELETE RESTRICT,
	FOREIGN KEY (apartment_unit_id) REFERENCES apartment_unit_table(id) ON DELETE RESTRICT
);

-- CREATE TABLE FOR RENT OBLIGATION
CREATE TABLE IF NOT EXISTS rent_obligation_table (
	id UUID PRIMARY KEY,
	lease_id UUID NOT NULL,
	reference_number VARCHAR(255) NOT NULL,
	billing_period VARCHAR(7) NOT NULL CONSTRAINT chk_billing_period_format CHECK (billing_period ~ '^[0-9]{4}-(0[1-9]|1[0-2])$'),
	amount_due NUMERIC NOT NULL,
	due_date DATE NOT NULL,
	lease_status VARCHAR(120) NOT NULL,
	is_active BOOLEAN DEFAULT true,
	created_by UUID,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by UUID,
	updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	version BIGINT NOT NULL DEFAULT 0,
	FOREIGN KEY (lease_id) REFERENCES lease_table(id) ON DELETE RESTRICT
);

-- CREATE TABLE FOR RENT PAYMENT
CREATE TABLE IF NOT EXISTS RentPaymentEntity (
	id UUID PRIMARY KEY,
	rent_obligation_id UUID NOT NULL,
	user_account_id UUID NOT NULL,
	reference VARCHAR(255) NOT NULL,
	amount_paid NUMERIC NOT NULL,
	date_paid DATE NOT NULL,
	payment_method VARCHAR(120) NOT NULL,
	notes TEXT,
	is_active BOOLEAN DEFAULT true,
	created_by UUID,
	created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_by UUID,
	updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	version BIGINT NOT NULL DEFAULT 0,
	FOREIGN KEY (rent_obligation_id) REFERENCES rent_obligation_table(id) ON DELETE RESTRICT,
	FOREIGN KEY (user_account_id) REFERENCES user_account_table(id) ON DELETE RESTRICT
);
