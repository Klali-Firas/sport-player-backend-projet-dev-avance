-- V2__init_competition_schema.sql

CREATE TABLE competition (
                             id BIGSERIAL PRIMARY KEY,
                             name VARCHAR(150) NOT NULL UNIQUE,
                             start_date DATE NOT NULL,
                             end_date DATE NOT NULL,
                             type VARCHAR(50) NOT NULL -- INTERNATIONAL, REGIONAL, NATIONAL
);

-- Junction table for Many-to-Many (Teams registering for Competitions)
CREATE TABLE competition_registration (
                                          competition_id BIGINT REFERENCES competition(id) ON DELETE CASCADE,
                                          team_id BIGINT REFERENCES team(id) ON DELETE CASCADE,
                                          registered_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                          PRIMARY KEY (competition_id, team_id)
);