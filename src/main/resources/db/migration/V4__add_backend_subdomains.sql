CREATE TABLE staff (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(50),
    role VARCHAR(30) NOT NULL CHECK (role IN ('TECHNICAL', 'ADMINISTRATIVE', 'MEDICAL')),
    team_id BIGINT REFERENCES team(id)
);
CREATE INDEX idx_staff_team_id ON staff(team_id);

CREATE TABLE facility (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    type VARCHAR(100) NOT NULL,
    address VARCHAR(255) NOT NULL,
    status VARCHAR(30) NOT NULL CHECK (status IN ('OPERATIONAL', 'MAINTENANCE', 'CLOSED')),
    capacity INTEGER NOT NULL CHECK (capacity >= 0)
);

CREATE TABLE equipment (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    category VARCHAR(100) NOT NULL,
    quantity INTEGER NOT NULL CHECK (quantity >= 0),
    status VARCHAR(30) NOT NULL CHECK (status IN ('AVAILABLE', 'IN_USE', 'MAINTENANCE', 'RETIRED')),
    location VARCHAR(255),
    facility_id BIGINT REFERENCES facility(id)
);
CREATE INDEX idx_equipment_facility_id ON equipment(facility_id);

CREATE TABLE achievement (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    description VARCHAR(2000),
    level VARCHAR(30) NOT NULL CHECK (level IN ('BRONZE', 'SILVER', 'GOLD', 'PLATINUM')),
    awarded_at DATE NOT NULL,
    recipient_type VARCHAR(30) NOT NULL CHECK (recipient_type IN ('PLAYER', 'TEAM', 'STAFF')),
    recipient_id BIGINT NOT NULL,
    CONSTRAINT achievement_recipient_reference_note CHECK (recipient_id > 0)
);

CREATE TABLE regulation (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    summary VARCHAR(2000) NOT NULL,
    category VARCHAR(100) NOT NULL,
    jurisdiction VARCHAR(150) NOT NULL,
    effective_date DATE NOT NULL,
    review_date DATE,
    document_url VARCHAR(2048),
    status VARCHAR(30) NOT NULL CHECK (status IN ('DRAFT', 'ACTIVE', 'ARCHIVED'))
);

CREATE INDEX idx_team_sport_category_id ON team(sport_category_id);

COMMENT ON COLUMN achievement.recipient_id IS
    'ID in the resource named by recipient_type (PLAYER, TEAM, or STAFF); intentionally not a polymorphic foreign key.';
