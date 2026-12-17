import org.example.dao.BookingDao;
import org.example.dao.BookingService;
import org.example.dao.PaymentGateway;
import org.example.entity.Booking;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingDao bookingDao;

    @Mock
    private PaymentGateway paymentGateway;

    @InjectMocks
    private BookingService bookingService;

    // 1. Success path + verify + times + ArgumentCaptor
    @Test
    void createBooking_Success() {
        when(paymentGateway.charge(200.0)).thenReturn(true);

        String result = bookingService.createBooking("B1", "Alice", 2, 200.0, 5);

        assertEquals("BOOKED", result);
        verify(paymentGateway, times(1)).charge(200.0);

        ArgumentCaptor<Booking> captor = ArgumentCaptor.forClass(Booking.class);
        verify(bookingDao, times(1)).save(captor.capture());

        Booking saved = captor.getValue();
        assertEquals("B1", saved.getId());
        assertEquals("Alice", saved.getCustomerName());
        assertEquals("CONFIRMED", saved.getStatus());
    }

    // 2. Payment-failure path + verify(never())
    @Test
    void createBooking_PaymentFailure() {
        when(paymentGateway.charge(150.0)).thenReturn(false);

        String result = bookingService.createBooking("B2", "Bob", 1, 150.0, 5);

        assertEquals("PAYMENT_FAILED", result);
        verify(paymentGateway, times(1)).charge(150.0);
        verify(bookingDao, never()).save(any());
    }

    // 3. Database-failure path using thenThrow
    @Test
    void createBooking_DatabaseFailure() {
        when(paymentGateway.charge(300.0)).thenReturn(true);
        doThrow(new RuntimeException("DB is down")).when(bookingDao).save(any(Booking.class));

        RuntimeException ex = assertThrows(RuntimeException.class, () ->
                bookingService.createBooking("B3", "Charlie", 3, 300.0, 5)
        );
        assertEquals("DB is down", ex.getMessage());
    }

    // 4. Optional-returning method test (found & empty)
    @Test
    void getBookingById_FoundAndEmpty() {
        Booking b = new Booking("B1", "Alice", 2, 200.0, "CONFIRMED");
        when(bookingDao.findById("B1")).thenReturn(Optional.of(b));
        when(bookingDao.findById("B9")).thenReturn(Optional.empty());

        assertTrue(bookingService.getBookingById("B1").isPresent());
        assertEquals("Alice", bookingService.getBookingById("B1").get().getCustomerName());
        assertTrue(bookingService.getBookingById("B9").isEmpty());
    }

    // 5. Stream-based method test
    @Test
    void getConfirmedCustomerNames() {
        List<Booking> all = List.of(
                new Booking("B1", "Alice", 2, 200.0, "CONFIRMED"),
                new Booking("B2", "Bob", 1, 100.0, "CANCELLED"),
                new Booking("B3", "Charlie", 4, 400.0, "CONFIRMED")
        );
        when(bookingDao.findAll()).thenReturn(all);

        List<String> names = bookingService.getConfirmedCustomerNames();

        assertEquals(List.of("Alice", "Charlie"), names);
    }

    // 6. Parameterized test for the seat-availability rule
    @ParameterizedTest
    @CsvSource({
            "1, 5, true",
            "5, 5, true",
            "6, 5, false",
            "0, 5, false",
            "-1, 5, false"
    })
    void hasAvailableSeats_Parameterized(int requested, int available, boolean expected) {
        assertEquals(expected, bookingService.hasAvailableSeats(requested, available));
    }
}