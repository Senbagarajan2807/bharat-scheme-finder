-- Run this manually if you prefer to create the schema yourself
-- instead of relying on Hibernate's ddl-auto=update.

CREATE DATABASE scheme_finder_db;

\c scheme_finder_db;

CREATE TABLE IF NOT EXISTS schemes (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description VARCHAR(2000),
    category VARCHAR(100),
    state VARCHAR(100),
    min_age INTEGER,
    max_age INTEGER,
    max_income DOUBLE PRECISION,
    eligibility_criteria VARCHAR(3000)
);

CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    age INTEGER,
    income DOUBLE PRECISION,
    category VARCHAR(100),
    state VARCHAR(100)
);
