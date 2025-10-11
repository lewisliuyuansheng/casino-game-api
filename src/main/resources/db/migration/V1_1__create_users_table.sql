CREATE TABLE IF NOT EXISTS users
(
    id                serial PRIMARY KEY,
    first_name        VARCHAR(255) NOT NULL,
    last_name         VARCHAR(255) NOT NULL,
    date_of_birth     TIMESTAMP,
    username          VARCHAR(255) NOT NULL UNIQUE,
    password          VARCHAR(255) NOT NULL,
    balance           INT NOT NULL,
    created_at        TIMESTAMP,   
);