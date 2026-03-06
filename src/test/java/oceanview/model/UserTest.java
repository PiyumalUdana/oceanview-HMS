package oceanview.model;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Timestamp;

import org.junit.jupiter.api.Test;

/**
 * JUnit tests for User model class - Ocean View Resort.
 * Tests model getters, setters, and constructor variants.
 */
public class UserTest {

    @Test
    void testUserCreation_DefaultConstructor() {
        User user = new User();
        assertNotNull(user, "User should be created");
        assertEquals(0, user.getUserId());
        assertNull(user.getUsername());
        assertNull(user.getRole());
    }

    @Test
    void testUserSettersAndGetters() {
        User user = new User();
        user.setUserId(1);
        user.setUsername("admin");
        user.setPassword("admin123");
        user.setFullName("System Administrator");
        user.setEmail("admin@oceanview.lk");
        user.setPhone("0912234567");
        user.setRole("admin");

        assertEquals(1, user.getUserId());
        assertEquals("admin", user.getUsername());
        assertEquals("admin123", user.getPassword());
        assertEquals("System Administrator", user.getFullName());
        assertEquals("admin@oceanview.lk", user.getEmail());
        assertEquals("0912234567", user.getPhone());
        assertEquals("admin", user.getRole());
    }

    @Test
    void testUserConstructorWithoutId() {
        User user = new User("staff1", "pass123", "Kamal Perera", "kamal@oceanview.lk", "0771234567", "staff");
        assertEquals("staff1", user.getUsername());
        assertEquals("pass123", user.getPassword());
        assertEquals("Kamal Perera", user.getFullName());
        assertEquals("kamal@oceanview.lk", user.getEmail());
        assertEquals("0771234567", user.getPhone());
        assertEquals("staff", user.getRole());
    }

    @Test
    void testUserConstructorWithId() {
        User user = new User(5, "staff2", "pass456", "Nimal Silva", "nimal@oceanview.lk", "0772345678", "staff");
        assertEquals(5, user.getUserId());
        assertEquals("staff2", user.getUsername());
        assertEquals("Nimal Silva", user.getFullName());
    }

    @Test
    void testUserTimestamps() {
        User user = new User();
        Timestamp now = new Timestamp(System.currentTimeMillis());
        user.setCreatedAt(now);
        user.setUpdatedAt(now);

        assertEquals(now, user.getCreatedAt());
        assertEquals(now, user.getUpdatedAt());
    }

    @Test
    void testUserToString_ContainsKeyInfo() {
        User user = new User(1, "admin", "pass", "Admin User", "admin@test.com", "123", "admin");
        String result = user.toString();
        assertTrue(result.contains("admin"));
        assertTrue(result.contains("Admin User"));
    }

    @Test
    void testUserRoleValues() {
        User user = new User();
        user.setRole("admin");
        assertEquals("admin", user.getRole());
        user.setRole("staff");
        assertEquals("staff", user.getRole());
    }
}

