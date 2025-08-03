-- Users table
CREATE TABLE users (
    user_id NUMBER PRIMARY KEY,
    username VARCHAR2(50) UNIQUE NOT NULL,
    password VARCHAR2(100) NOT NULL,
    email VARCHAR2(100) UNIQUE NOT NULL,
    first_name VARCHAR2(50) NOT NULL,
    last_name VARCHAR2(50) NOT NULL,
    user_type VARCHAR2(10) CHECK (user_type IN ('ADMIN', 'PASSENGER')) NOT NULL,
    user_category VARCHAR2(20) CHECK (user_category IN ('REGULAR', 'STUDENT', 'SENIOR')),
    is_active NUMBER(1) DEFAULT 1,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Sequence for users
CREATE SEQUENCE user_seq START WITH 1 INCREMENT BY 1;

-- Trips table
CREATE TABLE trips (
    trip_id NUMBER PRIMARY KEY,
    origin VARCHAR2(100) NOT NULL,
    destination VARCHAR2(100) NOT NULL,
    departure_time TIMESTAMP NOT NULL,
    arrival_time TIMESTAMP NOT NULL,
    travel_type VARCHAR2(20) CHECK (travel_type IN ('CITY', 'INTER_CITY')) NOT NULL,
    bus_capacity NUMBER NOT NULL,
    available_seats NUMBER NOT NULL,
    base_price NUMBER(10,2) NOT NULL,
    is_active NUMBER(1) DEFAULT 1
);

ALTER TABLE trips
ADD (
    bus_capacity NUMBER NOT NULL,
    available_seats NUMBER NOT NULL,
    base_price NUMBER(10,2) NOT NULL,
    is_active NUMBER(1) DEFAULT 1
);

-- Sequence for trips
CREATE SEQUENCE trip_seq START WITH 1 INCREMENT BY 1;

-- Fare configuration table
CREATE TABLE fare_config (
    config_id NUMBER PRIMARY KEY,
    config_name VARCHAR2(50) UNIQUE NOT NULL,
    config_value VARCHAR2(100) NOT NULL,
    description VARCHAR2(200)
); 

-- Tickets table
CREATE TABLE tickets (
    ticket_id NUMBER PRIMARY KEY,
    ticket_type VARCHAR2(20) CHECK (ticket_type IN ('ONE_TRIP', 'DAILY_PASS', 'WEEKLY_PASS', 'MONTHLY_PASS')) NOT NULL,
    travel_type VARCHAR2(20) CHECK (travel_type IN ('CITY', 'INTER_CITY')) NOT NULL,
    user_id NUMBER REFERENCES users(user_id) NOT NULL,
    trip_id NUMBER REFERENCES trips(trip_id),
    purchase_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    price NUMBER(10,2) NOT NULL,
    discount_applied NUMBER(10,2) DEFAULT 0,
    final_price NUMBER(10,2) NOT NULL,
    is_used NUMBER(1) DEFAULT 0,
    valid_until TIMESTAMP
);
ALTER TABLE tickets
ADD 
(
 travel_type VARCHAR2(20) CHECK (travel_type IN ('CITY', 'INTER_CITY')) NOT NULL,discount_applied NUMBER(10,2) DEFAULT 0,
    final_price NUMBER(10,2) NOT NULL,
    is_used NUMBER(1) DEFAULT 0,
    valid_until TIMESTAMP
);

-- Sequence for tickets
CREATE SEQUENCE ticket_seq START WITH 1 INCREMENT BY 1;

-- Purchase history table
CREATE TABLE purchase_history (
    purchase_id NUMBER PRIMARY KEY,
    user_id NUMBER REFERENCES users(user_id) NOT NULL,
    ticket_id NUMBER REFERENCES tickets(ticket_id) NOT NULL,
    purchase_timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP NOT NULL,
    payment_method VARCHAR2(50),
    payment_status VARCHAR2(20) DEFAULT 'COMPLETED'
);

-- Sequence for purchase history
CREATE SEQUENCE purchase_seq START WITH 1 INCREMENT BY 1;
CREATE TABLE fare_rules (
    rule_id NUMBER PRIMARY KEY,
    rule_name VARCHAR2(50) NOT NULL,
    user_category VARCHAR2(20) CHECK (user_category IN ('REGULAR', 'STUDENT', 'SENIOR', 'EVENING')),
    ticket_type VARCHAR2(20) CHECK (ticket_type IN ('ONE_TRIP', 'DAILY_PASS', 'WEEKLY_PASS', 'MONTHLY_PASS')),
    travel_type VARCHAR2(20) CHECK (travel_type IN ('CITY', 'INTER_CITY')),
    discount_percentage NUMBER(5,2),
    is_time_based NUMBER(1) DEFAULT 0,
    start_time VARCHAR2(5),
    end_time VARCHAR2(5),
    min_fare NUMBER(10,2),
    max_discount NUMBER(5,2) DEFAULT 50.00
);

CREATE SEQUENCE fare_rule_seq START WITH 1 INCREMENT BY 1;
ALTER TABLE trips ADD (
    operating_days VARCHAR2(50), -- For weekly/monthly passes
    is_recurring NUMBER(1) DEFAULT 0
);
ALTER TABLE tickets ADD (
    qr_code_ref VARCHAR2(100), -- For ticket validation
    evening_fare_applied NUMBER(1) DEFAULT 0
);
ALTER TABLE users MODIFY (
    user_category VARCHAR2(20) CHECK (user_category IN ('REGULAR', 'STUDENT', 'SENIOR', 'EVENING'))
);
ALTER TABLE tickets MODIFY (
    valid_until TIMESTAMP NOT NULL -- Should be mandatory for time-limited tickets
);
-- For frequent searches
CREATE INDEX idx_trips_route ON trips(origin, destination, travel_type);
CREATE INDEX idx_tickets_user ON tickets(user_id);
CREATE INDEX idx_purchase_history_user ON purchase_history(user_id);
-- Base fares
INSERT INTO fare_config VALUES (1, 'CITY_BASE_FARE', '2.50', 'Base fare for city travel');
INSERT INTO fare_config VALUES (2, 'INTER_CITY_BASE_FARE', '10.00', 'Base fare for inter-city travel');

-- Discounts
INSERT INTO fare_rules VALUES (fare_rule_seq.NEXTVAL, 'STUDENT_DISCOUNT', 'STUDENT', NULL, NULL, 20.00, 0, NULL, NULL, NULL, 50.00);
INSERT INTO fare_rules VALUES (fare_rule_seq.NEXTVAL, 'SENIOR_DISCOUNT', 'SENIOR', NULL, NULL, 30.00, 0, NULL, NULL, NULL, 50.00);
INSERT INTO fare_rules VALUES (fare_rule_seq.NEXTVAL, 'EVENING_DISCOUNT', 'EVENING', 'ONE_TRIP', NULL, 15.00, 1, '19:00', '23:59', NULL, 50.00);

-- Auto-update available seats
CREATE OR REPLACE TRIGGER update_available_seats
AFTER INSERT ON tickets
FOR EACH ROW
BEGIN
    UPDATE trips 
    SET available_seats = available_seats - 1
    WHERE trip_id = :NEW.trip_id;
END;
/

-- Set valid_until based on ticket type
CREATE OR REPLACE TRIGGER set_ticket_validity
BEFORE INSERT ON tickets
FOR EACH ROW
BEGIN
    IF :NEW.ticket_type = 'DAILY_PASS' THEN
        :NEW.valid_until := TRUNC(:NEW.purchase_date) + 1;
    ELSIF :NEW.ticket_type = 'WEEKLY_PASS' THEN
        :NEW.valid_until := TRUNC(:NEW.purchase_date) + 7;
    ELSIF :NEW.ticket_type = 'MONTHLY_PASS' THEN
        :NEW.valid_until := ADD_MONTHS(TRUNC(:NEW.purchase_date), 1);
    ELSE -- ONE_TRIP
        :NEW.valid_until := NULL;
    END IF;
END;
/
ALTER TABLE tickets ADD (
    created_by VARCHAR2(50),
    last_updated TIMESTAMP,
    last_updated_by VARCHAR2(50)
);
-- Ensure available_seats doesn't go negative
ALTER TABLE trips ADD CONSTRAINT chk_available_seats CHECK (available_seats >= 0);

-- Ensure valid prices
ALTER TABLE tickets ADD CONSTRAINT chk_positive_price CHECK (final_price > 0);


