-- MySQL 8 / InnoDB / utf8mb4
-- Flyway migration: V1__init.sql

CREATE TABLE airports (
  id BIGINT NOT NULL AUTO_INCREMENT,
  code VARCHAR(5) NOT NULL,
  name VARCHAR(120) NOT NULL,
  city VARCHAR(80) NOT NULL,
  timezone VARCHAR(60) NOT NULL,
  PRIMARY KEY (id),
  CONSTRAINT uk_airports_code UNIQUE (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE airlines (
  id BIGINT NOT NULL AUTO_INCREMENT,
  code VARCHAR(8) NOT NULL,
  name VARCHAR(120) NOT NULL,
  PRIMARY KEY (id),
  CONSTRAINT uk_airlines_code UNIQUE (code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE aircraft (
  id BIGINT NOT NULL AUTO_INCREMENT,
  tail_number VARCHAR(16) NOT NULL,
  model VARCHAR(80) NOT NULL,
  capacity INT NOT NULL,
  PRIMARY KEY (id),
  CONSTRAINT uk_aircraft_tail_number UNIQUE (tail_number),
  CONSTRAINT chk_aircraft_capacity CHECK (capacity >= 1)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE gates (
  id BIGINT NOT NULL AUTO_INCREMENT,
  gate_code VARCHAR(10) NOT NULL,
  terminal VARCHAR(20) NOT NULL,
  airport_id BIGINT NOT NULL,
  PRIMARY KEY (id),
  CONSTRAINT uk_gates_airport_gate_code UNIQUE (airport_id, gate_code),
  CONSTRAINT fk_gates_airport FOREIGN KEY (airport_id) REFERENCES airports(id)
    ON DELETE RESTRICT ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE INDEX idx_gates_airport_id ON gates(airport_id);

CREATE TABLE flights (
  id BIGINT NOT NULL AUTO_INCREMENT,
  flight_number VARCHAR(12) NOT NULL,
  type VARCHAR(12) NOT NULL,        -- ARRIVAL/DEPARTURE
  status VARCHAR(20) NOT NULL,      -- SCHEDULED/BOARDING/...
  scheduled_time DATETIME(6) NOT NULL,
  estimated_time DATETIME(6) NULL,

  airport_id BIGINT NOT NULL,
  airline_id BIGINT NOT NULL,
  aircraft_id BIGINT NULL,
  gate_id BIGINT NULL,

  PRIMARY KEY (id),

  CONSTRAINT uk_flights_airport_flightnumber_type_schedtime
    UNIQUE (airport_id, flight_number, type, scheduled_time),

  CONSTRAINT fk_flights_airport FOREIGN KEY (airport_id) REFERENCES airports(id)
    ON DELETE RESTRICT ON UPDATE CASCADE,

  CONSTRAINT fk_flights_airline FOREIGN KEY (airline_id) REFERENCES airlines(id)
    ON DELETE RESTRICT ON UPDATE CASCADE,

  CONSTRAINT fk_flights_aircraft FOREIGN KEY (aircraft_id) REFERENCES aircraft(id)
    ON DELETE SET NULL ON UPDATE CASCADE,

  CONSTRAINT fk_flights_gate FOREIGN KEY (gate_id) REFERENCES gates(id)
    ON DELETE SET NULL ON UPDATE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE INDEX idx_flights_airport_type_sched ON flights(airport_id, type, scheduled_time);
CREATE INDEX idx_flights_status ON flights(status);
