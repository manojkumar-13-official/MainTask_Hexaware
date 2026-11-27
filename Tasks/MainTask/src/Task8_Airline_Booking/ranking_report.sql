USE airline_booking;

INSERT INTO booking (flight_id, seat_id, passenger_id, fare)
VALUES
    (101, 3, 3, 6000.00),
    (101, 4, 4, 4000.00),
    (102, 5, 5, 7000.00);

UPDATE seat SET seat_status = 'BOOKED' WHERE seat_id IN (3, 4, 5);

-- ============================================================
-- TASK 3: Rank passengers by fare within each flight.
-- RANK() leaves gaps after ties; DENSE_RANK() does not.
-- ============================================================
SELECT f.flight_id, f.flight_name, p.passenger_name, b.fare,
    RANK() OVER (
        PARTITION BY b.flight_id
        ORDER BY b.fare DESC
    ) AS fare_rank,
    DENSE_RANK() OVER (
        PARTITION BY b.flight_id
        ORDER BY b.fare DESC
    ) AS dense_fare_rank
FROM booking AS b
JOIN passenger AS p ON p.passenger_id = b.passenger_id
JOIN flight AS f ON f.flight_id = b.flight_id
ORDER BY b.flight_id, b.fare DESC, p.passenger_name;


-- ============================================================
-- TASK 4: CTE report with running total revenue per flight.
-- The running total is ordered by booking date and booking_id.
-- ============================================================
WITH FareReport AS (
    SELECT
        f.flight_id,
        f.flight_name,
        p.passenger_name,
        b.fare,
        b.booking_id,
        b.booking_date
    FROM booking AS b
    JOIN passenger AS p ON p.passenger_id = b.passenger_id
    JOIN flight AS f ON f.flight_id = b.flight_id
)
SELECT
    flight_id,
    flight_name,
    passenger_name,
    fare,
    RANK() OVER (
        PARTITION BY flight_id
        ORDER BY fare DESC
    ) AS fare_rank,
    DENSE_RANK() OVER (
        PARTITION BY flight_id
        ORDER BY fare DESC
    ) AS dense_fare_rank,
    SUM(fare) OVER (
        PARTITION BY flight_id
        ORDER BY booking_date, booking_id
        ROWS BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW
    ) AS running_total_revenue
FROM FareReport
ORDER BY flight_id, booking_date, booking_id;

-- ============================================================
-- TASK 5: Correlated subquery - passengers whose fare is above
-- the average fare of their own flight.
-- ============================================================
SELECT p.passenger_id, p.passenger_name, b.flight_id, b.fare
FROM booking AS b
JOIN passenger AS p ON p.passenger_id = b.passenger_id
WHERE b.fare > (
    SELECT AVG(b2.fare)
    FROM booking AS b2
    WHERE b2.flight_id = b.flight_id
)
ORDER BY b.flight_id, b.fare DESC;
