CREATE TABLE IF NOT EXISTS bets
(
    id                serial PRIMARY KEY,
    game_id           LONG NOT NULL,
    bet               INT NOT NULL,
    user_id           LONG NOT NULL,
    status            INT NOT NULL,   
    created_at        TIMESTAMP,
    updated_at        TIMESTAMP,
);