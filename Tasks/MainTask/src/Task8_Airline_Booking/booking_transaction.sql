CREATE DATABASE airline_booking;
USE airline_booking;

CREATE TABLE flight (
    flight_id INT PRIMARY KEY,
    flight_name VARCHAR(100),
    source VARCHAR(50),
    destination VARCHAR(50)
);

CREATE TABLE passenger (
    passenger_id INT PRIMARY KEY,
    passenger_name VARCHAR(100),
    email VARCHAR(100)
);

CREATE TABLE seat (
    seat_id INT PRIMARY KEY,
    flight_id INT NOT NULL,
    seat_number VARCHAR(10) NOT NULL,
    seat_status VARCHAR(20) NOT NULL DEFAULT 'AVAILABLE',
    CONSTRAINT fk_seat_flight FOREIGN KEY (flight_id)
        REFERENCES flight(flight_id),
    CONSTRAINT uq_flight_seat_number UNIQUE (flight_id, seat_number)
);

CREATE TABLE booking (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    flight_id INT NOT NULL,
    seat_id INT NOT NULL,
    passenger_id INT NOT NULL,
    fare DECIMAL(10,2) NOT NULL,
    booking_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_booking_flight FOREIGN KEY (flight_id)
        REFERENCES flight(flight_id),
    CONSTRAINT fk_booking_seat FOREIGN KEY (seat_id)
        REFERENCES seat(seat_id),
    CONSTRAINT fk_booking_passenger FOREIGN KEY (passenger_id)
        REFERENCES passenger(passenger_id),
    -- Final protection against two bookings for the same seat.
    CONSTRAINT uq_booking_seat UNIQUE (seat_id)
);
-- ---------- Sample master data ----------
INSERT INTO flight
    (flight_id, flight_name, source, destination)
VALUES
    (101, 'Indigo 6E101', 'Chennai', 'Delhi'),
    (102, 'Air India AI102', 'Mumbai', 'Bangalore');

INSERT INTO passenger (passenger_id, passenger_name, email)
VALUES
    (1, 'Arun', 'arun@gmail.com'),
    (2, 'Bala', 'bala@gmail.com'),
    (3, 'Charan', 'charan@gmail.com'),
    (4, 'David', 'david@gmail.com'),
    (5, 'Ezhil', 'ezhil@gmail.com');

INSERT INTO seat (seat_id, flight_id, seat_number, seat_status)
VALUES
    (1, 101, 'A1', 'AVAILABLE'),
    (2, 101, 'A2', 'AVAILABLE'),
    (3, 101, 'A3', 'AVAILABLE'),
    (4, 101, 'A4', 'AVAILABLE'),
    (5, 102, 'B1', 'AVAILABLE'),
    (6, 102, 'B2', 'AVAILABLE');

-- ============================================================
-- TASK 1: Booking transaction using SELECT ... FOR UPDATE
-- Call the procedure to book a seat.
-- Example: CALL book_seat(101, 1, 1, 5000.00);
-- ============================================================

DROP PROCEDURE IF EXISTS book_seat;
DELIMITER //
CREATE PROCEDURE book_seat(
    IN p_flight_id INT,
    IN p_seat_id INT,
    IN p_passenger_id INT,
    IN p_fare DECIMAL(10,2)
)
BEGIN
    DECLARE v_status VARCHAR(20) DEFAULT NULL;

    -- Any SQL error, including a rejected booking, cancels the transaction.
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    -- SELECT INTO returns NOT FOUND when the seat does not exist.
    DECLARE CONTINUE HANDLER FOR NOT FOUND
        SET v_status = NULL;

    START TRANSACTION;

    -- Lock this seat row until COMMIT or ROLLBACK.
    SELECT seat_status
      INTO v_status
      FROM seat
     WHERE seat_id = p_seat_id
       AND flight_id = p_flight_id
     FOR UPDATE;

    IF v_status IS NULL THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Seat not found for this flight';
    ELSEIF v_status <> 'AVAILABLE' THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Seat already booked';
    ELSE
        INSERT INTO booking (flight_id, seat_id, passenger_id, fare)
        VALUES (p_flight_id, p_seat_id, p_passenger_id, p_fare);

        UPDATE seat
           SET seat_status = 'BOOKED'
         WHERE seat_id = p_seat_id
           AND flight_id = p_flight_id;

        COMMIT;
    END IF;
END //
DELIMITER ;

CALL book_seat(101, 1, 1, 5000.00);

SELECT * FROM booking ORDER BY booking_id;
SELECT * FROM seat ORDER BY seat_id;

-- ============================================================
-- TASK 2: Two-session concurrency simulation
-- IMPORTANT: Open TWO separate MySQL connections/windows.
-- Use the following steps manually; do not run both sessions
-- sequentially in one connection.
-- ============================================================

SELECT s.seat_id, s.seat_number, s.seat_status,
       COUNT(b.booking_id) AS booking_count
  FROM seat AS s
  LEFT JOIN booking AS b ON b.seat_id = s.seat_id
 WHERE s.seat_id = 2
 GROUP BY s.seat_id, s.seat_number, s.seat_status;
