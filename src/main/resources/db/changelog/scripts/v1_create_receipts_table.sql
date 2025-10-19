--liquibase formatted sql

--changeset aidar:1
CREATE TABLE receipts (
    id BIGINT PRIMARY KEY,
    created_at TIMESTAMP,
    total_amount DOUBLE
);