package oceanview.service;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;

import oceanview.model.User;

/**
 * JUnit tests for UserService class - Ocean View Resort
 * Tests staff management (CRUD) and authentication operations.
 * Note: These tests require a running MySQL database with the oceanview schema.
 */
public class UserServiceTest {

    private UserService userService;
    private String testUsername1 = "teststaff1_" + System.currentTimeMillis();
    private String testUsername2 = "teststaff2_" + System.currentTimeMillis();
    private String testPassword = "testpass123";

    @BeforeEach
    void setUp() {
        userService = UserService.getInstance();
    }

    @AfterEach
    void tearDown() throws SQLException {
        try {
            User user1 = userService.getUserByUsername(testUsername1);
            if (user1 != null) userService.deleteUser(user1.getUserId());
            User user2 = userService.getUserByUsername(testUsername2);
            if (user2 != null) userService.deleteUser(user2.getUserId());
        } catch (SQLException e) {
            // Ignore cleanup errors
        }
    }

    @Test
    void testRegisterUser_NewStaff_ReturnsTrue() throws SQLException {
        boolean result = userService.registerUser(testUsername1, testPassword, "Test Staff One", "test1@oceanview.lk", "0771234567", "staff");
        assertTrue(result, "Should successfully register new staff member");

        User createdUser = userService.getUserByUsername(testUsername1);
        assertNotNull(createdUser, "User should exist after registration");
        assertEquals(testUsername1, createdUser.getUsername());
        assertEquals("Test Staff One", createdUser.getFullName());
        assertEquals("staff", createdUser.getRole());
        assertEquals("test1@oceanview.lk", createdUser.getEmail());
    }

    @Test
    void testRegisterUser_DuplicateUsername_ReturnsFalse() throws SQLException {
        userService.registerUser(testUsername1, testPassword, "First Staff", "first@oceanview.lk", "0771111111", "staff");
        boolean result = userService.registerUser(testUsername1, "differentpass", "Second Staff", "second@oceanview.lk", "0772222222", "admin");
        assertFalse(result, "Should not allow duplicate username registration");

        User user = userService.getUserByUsername(testUsername1);
        assertEquals("First Staff", user.getFullName(), "Original user should be unchanged");
    }

    @Test
    void testAuthenticate_ValidCredentials_ReturnsUser() throws SQLException {
        userService.registerUser(testUsername1, testPassword, "Auth Test Staff", "auth@oceanview.lk", "0773333333", "admin");
        User result = userService.authenticate(testUsername1, testPassword);
        assertNotNull(result, "Should return user for valid credentials");
        assertEquals(testUsername1, result.getUsername());
        assertEquals("admin", result.getRole());
        assertEquals("Auth Test Staff", result.getFullName());
    }

    @Test
    void testAuthenticate_InvalidCredentials_ReturnsNull() throws SQLException {
        userService.registerUser(testUsername1, testPassword, "Invalid Test", "", "", "staff");
        User result = userService.authenticate(testUsername1, "wrongpassword");
        assertNull(result, "Should return null for invalid credentials");
    }

    @Test
    void testGetAllUsers_ReturnsUserList() throws SQLException {
        userService.registerUser(testUsername1, testPassword, "Staff One", "", "", "staff");
        userService.registerUser(testUsername2, testPassword, "Staff Two", "", "", "admin");

        List<User> allUsers = userService.getAllUsers();
        assertNotNull(allUsers, "Should return user list");
        assertTrue(allUsers.size() >= 2, "Should contain at least our test users");

        boolean found1 = allUsers.stream().anyMatch(u -> testUsername1.equals(u.getUsername()));
        boolean found2 = allUsers.stream().anyMatch(u -> testUsername2.equals(u.getUsername()));
        assertTrue(found1, "Should contain first test user");
        assertTrue(found2, "Should contain second test user");
    }

    @Test
    void testUpdateUser_ExistingUser_ReturnsTrue() throws SQLException {
        userService.registerUser(testUsername1, testPassword, "Original Name", "old@oceanview.lk", "0770000000", "staff");
        User user = userService.getUserByUsername(testUsername1);
        assertNotNull(user);

        user.setFullName("Updated Name");
        user.setEmail("new@oceanview.lk");
        user.setRole("admin");
        boolean result = userService.updateUser(user);
        assertTrue(result, "Should successfully update user");

        User updated = userService.getUserById(user.getUserId());
        assertEquals("Updated Name", updated.getFullName());
        assertEquals("new@oceanview.lk", updated.getEmail());
        assertEquals("admin", updated.getRole());
    }

    @Test
    void testDeleteUser_ExistingUser_ReturnsTrue() throws SQLException {
        userService.registerUser(testUsername1, testPassword, "Delete Test", "", "", "staff");
        User user = userService.getUserByUsername(testUsername1);
        assertNotNull(user);

        boolean result = userService.deleteUser(user.getUserId());
        assertTrue(result, "Should successfully delete user");

        User deleted = userService.getUserByUsername(testUsername1);
        assertNull(deleted, "User should not exist after deletion");
    }
}