--liquibase formatted sql

--changeset corebanking:001-create-schema

CREATE TABLE users (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    version INTEGER NOT NULL DEFAULT 0,
    first_name VARCHAR(255),
    last_name VARCHAR(255),
    tc_kimlik VARCHAR(11),
    creation_date TIMESTAMP WITH TIME ZONE,
    password VARCHAR(255),
    phone_number VARCHAR(255)
);

CREATE TABLE accounts (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    version INTEGER NOT NULL DEFAULT 0,
    currency VARCHAR(255),
    balance NUMERIC(19, 2),
    account_status VARCHAR(255)
);

CREATE TABLE processes (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    version INTEGER NOT NULL DEFAULT 0,
    transaction_id UUID,
    message VARCHAR(255),
    process_status VARCHAR(255),
    creation_time TIMESTAMP WITH TIME ZONE
);

CREATE TABLE transactions (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    version INTEGER NOT NULL DEFAULT 0,
    source_account_id UUID,
    target_account_id UUID,
    fund_transfer_amount NUMERIC(19, 2),
    fee NUMERIC(19, 2),
    creation_date TIMESTAMP WITH TIME ZONE,
    completion_date TIMESTAMP WITH TIME ZONE,
    transaction_status VARCHAR(255)
);

CREATE TABLE transaction_requests (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    version INTEGER NOT NULL DEFAULT 0,
    user_id UUID,
    account_id UUID,
    target_account_id UUID,
    fund_transfer_amount NUMERIC(19, 2),
    agreed_fee NUMERIC(19, 2),
    creation_date TIMESTAMP WITH TIME ZONE
);

CREATE TABLE user_account_relations (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    version INTEGER NOT NULL DEFAULT 0,
    user_id UUID,
    account_id UUID,
    create_date TIMESTAMP WITH TIME ZONE,
    iban VARCHAR(255),
    riza_id UUID
);
