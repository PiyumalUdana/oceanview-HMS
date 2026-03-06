package oceanview.model;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Date;

import org.junit.jupiter.api.Test;

/**
 * JUnit tests for Reservation model class - Ocean View Resort.
 * Tests model getters, setters, and night calculation logic.
 */
public class ReservationTest {

    @Test
    void testReservationCreation_DefaultConstructor() {
        Reservation reservation = new Reservation();
        assertNotNull(reservation, "Reservation should be created");
        assertEquals(0, reservation.getReservationId());
        assertNull(reservation.getReservationNumber());
        assertNull(reservation.getStatus());
    }

    @Test
    void testReservationSettersAndGetters() {
        Reservation reservation = new Reservation();
        reservation.setReservationId(1);
        reservation.setReservationNumber("RES00001");
        reservation.setGuestId(10);
        reservation.setRoomId(5);
        reservation.setCheckInDate(Date.valueOf("2025-03-01"));
        reservation.setCheckOutDate(Date.valueOf("2025-03-05"));
        reservation.setStatus("confirmed");
        reservation.setNotes("Ocean view room requested");
        reservation.setCreatedBy(1);

        assertEquals(1, reservation.getReservationId());
        assertEquals("RES00001", reservation.getReservationNumber());
        assertEquals(10, reservation.getGuestId());
        assertEquals(5, reservation.getRoomId());
        assertEquals("confirmed", reservation.getStatus());
        assertEquals("Ocean view room requested", reservation.getNotes());
        assertEquals(1, reservation.getCreatedBy());
    }

    @Test
    void testGetNights_FourNightStay() {
        Reservation reservation = new Reservation();
        reservation.setCheckInDate(Date.valueOf("2025-03-01"));
        reservation.setCheckOutDate(Date.valueOf("2025-03-05"));

        assertEquals(4, reservation.getNights(), "Should calculate 4 nights between March 1 and March 5");
    }

    @Test
    void testGetNights_SingleNightStay() {
        Reservation reservation = new Reservation();
        reservation.setCheckInDate(Date.valueOf("2025-06-15"));
        reservation.setCheckOutDate(Date.valueOf("2025-06-16"));

        assertEquals(1, reservation.getNights(), "Should calculate 1 night");
    }

    @Test
    void testGetNights_SameDayStay_ReturnsOneNight() {
        Reservation reservation = new Reservation();
        reservation.setCheckInDate(Date.valueOf("2025-03-01"));
        reservation.setCheckOutDate(Date.valueOf("2025-03-01"));

        assertEquals(1, reservation.getNights(), "Same day should return minimum 1 night");
    }

    @Test
    void testGetNights_NullDates_ReturnsZero() {
        Reservation reservation = new Reservation();
        assertEquals(0, reservation.getNights(), "Null dates should return 0 nights");
    }

    @Test
    void testGetNights_LongStay() {
        Reservation reservation = new Reservation();
        reservation.setCheckInDate(Date.valueOf("2025-01-01"));
        reservation.setCheckOutDate(Date.valueOf("2025-01-31"));

        assertEquals(30, reservation.getNights(), "Should calculate 30 nights for January stay");
    }

    @Test
    void testJoinedFields_GuestAndRoomInfo() {
        Reservation reservation = new Reservation();
        reservation.setGuestName("John Smith");
        reservation.setGuestContact("0771112233");
        reservation.setRoomNumber("301");
        reservation.setRoomTypeName("Suite");
        reservation.setRatePerNight(25000.00);
        reservation.setCreatedByUsername("admin");

        assertEquals("John Smith", reservation.getGuestName());
        assertEquals("0771112233", reservation.getGuestContact());
        assertEquals("301", reservation.getRoomNumber());
        assertEquals("Suite", reservation.getRoomTypeName());
        assertEquals(25000.00, reservation.getRatePerNight(), 0.01);
        assertEquals("admin", reservation.getCreatedByUsername());
    }

    @Test
    void testToString_ContainsKeyInfo() {
        Reservation reservation = new Reservation();
        reservation.setReservationId(1);
        reservation.setReservationNumber("RES00001");
        reservation.setStatus("confirmed");

        String result = reservation.toString();
        assertTrue(result.contains("RES00001"));
        assertTrue(result.contains("confirmed"));
    }
}

