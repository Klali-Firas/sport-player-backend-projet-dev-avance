CREATE TABLE training_session (
                                  id BIGSERIAL PRIMARY KEY,
                                  player_id BIGINT REFERENCES player(id) ON DELETE CASCADE,
                                  type VARCHAR(50) NOT NULL, -- CARDIO, STRENGTH, TACTICAL, RECOVERY
                                  intensity VARCHAR(50) NOT NULL, -- LOW, MEDIUM, HIGH
                                  duration_minutes INT NOT NULL,
                                  scheduled_date TIMESTAMP NOT NULL,
                                  notes VARCHAR(255)
);