--liquibase formatted sql

--changeset aidar:1
CREATE TABLE IF NOT EXISTS consumption_mark (
    id BIGINT PRIMARY KEY,
    consumed BOOLEAN
);