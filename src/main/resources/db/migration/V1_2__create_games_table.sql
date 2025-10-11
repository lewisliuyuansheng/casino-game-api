CREATE TABLE IF NOT EXISTS games
(
    id serial PRIMARY KEY,,
    name VARCHAR(50) UNIQUE NOT NULL,
    url VARCHAR(255) NOT NULL,
    description VARCHAR(255) NOT NULL,
    max_bet INTEGER NOT NULL,
    min_bet INTEGER NOT NULL,
    winning_multiplier INTEGER NOT NULL,
    chance_of_winning DOUBLE NOT NULL
);