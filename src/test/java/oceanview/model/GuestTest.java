package oceanview.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * JUnit tests for Guest model class - Ocean View Resort.
 * Tests model getters, setters, and constructor variants.
 */
public class GuestTest {

    @Test
    void testGuestCreation_DefaultConstructor() {
        Guest guest = new Guest();
        assertNotNull(guest, "Guest should be created");
        assertEquals(0, guest.getGuestId());
        assertNull(guest.getName());
    }

    @Test
    void testGuestSettersAndGetters() {
        Guest guest = new Guest();
        guest.setGuestId(1);
        guest.setName("John Smith");
        guest.setAddress("45 Beach Road, Colombo 03");
        guest.setContact("0771112233");
        guest.setEmail("john@email.com");
        guest.setIdNumber("200012345678");

        assertEquals(1, guest.getGuestId());
        assertEquals("John Smith", guest.getName());
        assertEquals("45 Beach Road, Colombo 03", guest.getAddress());
        assertEquals("0771112233", guest.getContact());
        assertEquals("john@email.com", guest.getEmail());
        assertEquals("200012345678", guest.getIdNumber());
    }

    @Test
    void testGuestConstructorWithoutId() {
        Guest guest = new Guest("Sarah Johnson", "12 Temple Lane", "0774445566", "sarah@email.com", "199987654321");
        assertEquals("Sarah Johnson", guest.getName());
        assertEquals("12 Temple Lane", guest.getAddress());
        assertEquals("0774445566", guest.getContact());
        assertEquals("sarah@email.com", guest.getEmail());
        assertEquals("199987654321", guest.getIdNumber());
    }

    @Test
    void testGuestConstructorWithId() {
        Guest guest = new Guest(5, "David Fernando", "78 Galle Road", "0777788990", "david@email.com", "198856789123");
        assertEquals(5, guest.getGuestId());
        assertEquals("David Fernando", guest.getName());
        assertEquals("78 Galle Road", guest.getAddress());
    }

    @Test
    void testGuestToString_ContainsKeyInfo() {
        Guest guest = new Guest(1, "John Smith", "Address", "0771112233", "john@email.com", "NIC123");
        String result = guest.toString();
        assertTrue(result.contains("John Smith"));
        assertTrue(result.contains("0771112233"));
    }

    @Test
    void testGuestNullableFields() {
        Guest guest = new Guest("Test Guest", "Address", "0770000000", null, null);
        assertEquals("Test Guest", guest.getName());
        assertNull(guest.getEmail(), "Email should be nullable");
        assertNull(guest.getIdNumber(), "ID number should be nullable");
    }
}

