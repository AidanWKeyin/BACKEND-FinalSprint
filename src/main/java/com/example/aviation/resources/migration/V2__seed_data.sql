-- Basic seed data for demo

INSERT INTO airports (code, name, city, timezone) VALUES
  ('YHZ', 'Halifax Stanfield International Airport', 'Halifax', 'America/Halifax'),
  ('JFK', 'John F. Kennedy International Airport', 'New York', 'America/New_York');

INSERT INTO airlines (code, name) VALUES
  ('AC', 'Air Canada'),
  ('WS', 'WestJet'),
  ('DL', 'Delta Air Lines');

INSERT INTO aircraft (tail_number, model, capacity) VALUES
  ('C-FABC', 'A320', 150),
  ('C-GWST', 'B737-800', 174);

-- Gates (airport_id references inserted airports; assuming auto IDs start at 1)
INSERT INTO gates (gate_code, terminal, airport_id) VALUES
  ('A12', 'T1', 1),
  ('B07', 'T1', 1),
  ('C03', 'T4', 2);

-- Flights
INSERT INTO flights (
  flight_number, type, status, scheduled_time, estimated_time,
  airport_id, airline_id, aircraft_id, gate_id
) VALUES
  ('AC123', 'ARRIVAL', 'SCHEDULED', '2025-12-17 14:30:00.000000', '2025-12-17 14:45:00.000000', 1, 1, 1, 1),
  ('WS210', 'DEPARTURE', 'BOARDING', '2025-12-17 15:10:00.000000', NULL,                  1, 2, 2, 2),
  ('DL404', 'ARRIVAL', 'DELAYED',  '2025-12-17 16:00:00.000000', '2025-12-17 16:35:00.000000', 2, 3, NULL, 3);
