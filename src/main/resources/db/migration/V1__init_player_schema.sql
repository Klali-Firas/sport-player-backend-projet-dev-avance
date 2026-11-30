-- V1__init_player_schema.sql

-- 1. Sport Category (Sub-domain 1)
CREATE TABLE sport_category (
                                id BIGSERIAL PRIMARY KEY,
                                name VARCHAR(100) NOT NULL UNIQUE,
                                sub_category VARCHAR(100)
);

-- 2. Team (Sub-domain 3)
CREATE TABLE team (
                      id BIGSERIAL PRIMARY KEY,
                      name VARCHAR(150) NOT NULL UNIQUE,
                      sport_category_id BIGINT REFERENCES sport_category(id),
                      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 3. Player (Sub-domain 2 - Core Entity)
CREATE TABLE player (
                        id BIGSERIAL PRIMARY KEY,
                        first_name VARCHAR(100) NOT NULL,
                        last_name VARCHAR(100) NOT NULL,
                        date_of_birth DATE NOT NULL,
                        position VARCHAR(50),
                        team_id BIGINT REFERENCES team(id),
                        created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                        updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Indexes for performance (Serious projects always index foreign keys)
CREATE INDEX idx_player_team_id ON player(team_id);
CREATE INDEX idx_player_last_name ON player(last_name);