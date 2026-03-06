package oceanview.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * JUnit tests for Bill model class - Ocean View Resort.
 * Tests bill model getters, setters, and data integrity.
 */
public class BillTest {

    @Test
    void testBillCreation_DefaultConstructor() {
        Bill bill = new Bill();
        assertNotNull(bill, "Bill should be created");
        assertEquals(0, bill.getBillId());
        assertEquals(0, bill.getTotalNights());
        assertEquals(0.0, bill.getTotalAmount(), 0.01);
    }

    @Test
    void testBillSettersAndGetters() {
        Bill bill = new Bill();
        bill.setBillId(1);
        bill.setReservationId(10);
        bill.setTotalNights(3);
        bill.setRatePerNight(15000.00);
        bill.setRoomCharges(45000.00);
        bill.setAdditionalCharges(2000.00);
        bill.setTaxAmount(4700.00);
        bill.setTotalAmount(51700.00);
        bill.setStatus("pending");
        bill.setNotes("Minibar charges included");

        assertEquals(1, bill.getBillId());
        assertEquals(10, bill.getReservationId());
        assertEquals(3, bill.getTotalNights());
        assertEquals(15000.00, bill.getRatePerNight(), 0.01);
        assertEquals(45000.00, bill.getRoomCharges(), 0.01);
        assertEquals(2000.00, bill.getAdditionalCharges(), 0.01);
        assertEquals(4700.00, bill.getTaxAmount(), 0.01);
        assertEquals(51700.00, bill.getTotalAmount(), 0.01);
        assertEquals("pending", bill.getStatus());
        assertEquals("Minibar charges included", bill.getNotes());
    }

    @Test
    void testBillCalculation_StandardRoom_3Nights() {
        // Simulating: 3 nights × Rs. 8,500 + Rs. 0 additional + 10% tax
        int nights = 3;
        double rate = 8500.00;
        double additionalCharges = 0;

        double roomCharges = nights * rate; // 25,500
        double tax = (roomCharges + additionalCharges) * 0.10; // 2,550
        double total = roomCharges + additionalCharges + tax; // 28,050

        Bill bill = new Bill();
        bill.setTotalNights(nights);
        bill.setRatePerNight(rate);
        bill.setRoomCharges(roomCharges);
        bill.setAdditionalCharges(additionalCharges);
        bill.setTaxAmount(tax);
        bill.setTotalAmount(total);

        assertEquals(25500.00, bill.getRoomCharges(), 0.01);
        assertEquals(2550.00, bill.getTaxAmount(), 0.01);
        assertEquals(28050.00, bill.getTotalAmount(), 0.01);
    }

    @Test
    void testBillCalculation_SuiteRoom_WithAdditional() {
        // Simulating: 2 nights × Rs. 25,000 + Rs. 5,000 additional + 10% tax
        int nights = 2;
        double rate = 25000.00;
        double additionalCharges = 5000.00;

        double roomCharges = nights * rate; // 50,000
        double tax = (roomCharges + additionalCharges) * 0.10; // 5,500
        double total = roomCharges + additionalCharges + tax; // 60,500

        Bill bill = new Bill();
        bill.setTotalNights(nights);
        bill.setRatePerNight(rate);
        bill.setRoomCharges(roomCharges);
        bill.setAdditionalCharges(additionalCharges);
        bill.setTaxAmount(tax);
        bill.setTotalAmount(total);

        assertEquals(50000.00, bill.getRoomCharges(), 0.01);
        assertEquals(5500.00, bill.getTaxAmount(), 0.01);
        assertEquals(60500.00, bill.getTotalAmount(), 0.01);
    }

    @Test
    void testBillJoinedFields() {
        Bill bill = new Bill();
        bill.setReservationNumber("RES00001");
        bill.setGuestName("John Smith");
        bill.setGuestContact("0771112233");
        bill.setRoomNumber("301");
        bill.setRoomTypeName("Suite");
        bill.setGeneratedByUsername("admin");

        assertEquals("RES00001", bill.getReservationNumber());
        assertEquals("John Smith", bill.getGuestName());
        assertEquals("0771112233", bill.getGuestContact());
        assertEquals("301", bill.getRoomNumber());
        assertEquals("Suite", bill.getRoomTypeName());
        assertEquals("admin", bill.getGeneratedByUsername());
    }

    @Test
    void testBillToString_ContainsKeyInfo() {
        Bill bill = new Bill();
        bill.setBillId(1);
        bill.setReservationId(10);
        bill.setTotalAmount(28050.00);

        String result = bill.toString();
        assertTrue(result.contains("1"));
        assertTrue(result.contains("10"));
        assertTrue(result.contains("28050"));
    }
}

