--liquibase formatted sql

--changeset aidar:1
CREATE TABLE product_item (
    id BIGINT PRIMARY KEY,
    name VARCHAR(30),
    quantity DOUBLE,
    price DOUBLE,
    consumers_count DOUBLE,
);
