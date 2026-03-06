package oceanview.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * JUnit tests for Room and RoomType model classes - Ocean View Resort.
 * Tests model getters, setters, and data integrity.
 */
public class RoomTest {

    @Test
    void testRoomCreation_DefaultConstructor() {
        Room room = new Room();
        assertNotNull(room, "Room should be created");
        assertEquals(0, room.getRoomId());
        assertNull(room.getRoomNumber());
        assertNull(room.getStatus());
    }

    @Test
    void testRoomSettersAndGetters() {
        Room room = new Room("301", 3, 3, "available", "Suite - Third floor, Ocean view");
        assertEquals("301", room.getRoomNumber());
        assertEquals(3, room.getTypeId());
        assertEquals(3, room.getFloor());
        assertEquals("available", room.getStatus());
        assertEquals("Suite - Third floor, Ocean view", room.getDescription());
    }

    @Test
    void testRoomConstructorWithId() {
        Room room = new Room(1, "101", 1, 1, "available", "Standard room");
        assertEquals(1, room.getRoomId());
        assertEquals("101", room.getRoomNumber());
        assertEquals(1, room.getTypeId());
        assertEquals(1, room.getFloor());
        assertEquals("available", room.getStatus());
    }

    @Test
    void testRoomJoinedFields() {
        Room room = new Room();
        room.setTypeName("Deluxe");
        room.setRatePerNight(15000.00);

        assertEquals("Deluxe", room.getTypeName());
        assertEquals(15000.00, room.getRatePerNight(), 0.01);
    }

    @Test
    void testRoomStatusValues() {
        Room room = new Room();

        room.setStatus("available");
        assertEquals("available", room.getStatus());

        room.setStatus("occupied");
        assertEquals("occupied", room.getStatus());

        room.setStatus("maintenance");
        assertEquals("maintenance", room.getStatus());
    }

    @Test
    void testRoomTypeCreation() {
        RoomType roomType = new RoomType("Suite", "Luxury suite with ocean view", 25000.00, 4);
        assertEquals("Suite", roomType.getTypeName());
        assertEquals("Luxury suite with ocean view", roomType.getDescription());
        assertEquals(25000.00, roomType.getRatePerNight(), 0.01);
        assertEquals(4, roomType.getMaxCapacity());
    }

    @Test
    void testRoomTypeConstructorWithId() {
        RoomType roomType = new RoomType(1, "Standard", "Basic room", 8500.00, 2);
        assertEquals(1, roomType.getTypeId());
        assertEquals("Standard", roomType.getTypeName());
        assertEquals(8500.00, roomType.getRatePerNight(), 0.01);
        assertEquals(2, roomType.getMaxCapacity());
    }

    @Test
    void testRoomTypeToString() {
        RoomType roomType = new RoomType(1, "Penthouse", "Premium penthouse", 45000.00, 6);
        String result = roomType.toString();
        assertTrue(result.contains("Penthouse"));
        assertTrue(result.contains("45000"));
    }
}

