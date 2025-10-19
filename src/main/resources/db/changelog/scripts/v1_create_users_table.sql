--liquibase formatted sql

--changeset aidar:1
CREATE TABLE app_users (
    id BIGSERIAL PRIMARY KEY,
    tgId BIGINT,
    user_name VARCHAR(20),
    phone_number VARCHAR(17),
    bank_details VARCHAR(50)
);