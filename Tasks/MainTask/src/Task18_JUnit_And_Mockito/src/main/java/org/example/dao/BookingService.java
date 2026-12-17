package org.example.dao;

import org.example.entity.Booking;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class BookingService {
    private final BookingDao bookingDao;
    private final PaymentGateway paymentGateway;

    public BookingService(BookingDao bookingDao, PaymentGateway paymentGateway) {
        this.bookingDao = bookingDao;
        this.paymentGateway = paymentGateway;
    }

    // Seat-availability rule (must be between 1 and 10 seats)
    public boolean hasAvailableSeats(int requestedSeats, int availableSeats) {
        return requestedSeats > 0 && requestedSeats <= availableSeats;
    }

    // Creates a booking if seats are available and payment succeeds
    public String createBooking(String id, String customer, int seats, double amount, int availableSeats) {
        if (!hasAvailableSeats(seats, availableSeats)) {
            return "NO_SEATS";
        }

        boolean paid = paymentGateway.charge(amount);
        if (!paid) {
            return "PAYMENT_FAILED";
        }

        Booking booking = new Booking(id, customer, seats, amount, "CONFIRMED");
        bookingDao.save(booking);
        return "BOOKED";
    }

    // Optional-returning method
    public Optional<Booking> getBookingById(String id) {
        return bookingDao.findById(id);
    }

    // Stream-based method: returns names of customers with confirmed bookings
    public List<String> getConfirmedCustomerNames() {
        return bookingDao.findAll().stream()
                .filter(b -> "CONFIRMED".equals(b.getStatus()))
                .map(Booking::getCustomerName)
                .collect(Collectors.toList());
    }
}