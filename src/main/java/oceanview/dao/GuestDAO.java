package oceanview.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import oceanview.model.Guest;

/**
 * Data Access Object for Guest entity.
 * Handles all database operations related to hotel guests.
 */
public class GuestDAO {

    private Guest mapResultSet(ResultSet rs) throws SQLException {
        Guest guest = new Guest();
        guest.setGuestId(rs.getInt("guest_id"));
        guest.setName(rs.getString("name"));
        guest.setAddress(rs.getString("address"));
        guest.setContact(rs.getString("contact"));
        guest.setEmail(rs.getString("email"));
        guest.setIdNumber(rs.getString("id_number"));
        guest.setCreatedAt(rs.getTimestamp("created_at"));
        guest.setUpdatedAt(rs.getTimestamp("updated_at"));
        return guest;
    }

    public boolean addGuest(Guest guest) throws SQLException {
        String query = "INSERT INTO guests (name, address, contact, email, id_number) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, guest.getName());
            stmt.setString(2, guest.getAddress());
            stmt.setString(3, guest.getContact());
            stmt.setString(4, guest.getEmail());
            stmt.setString(5, guest.getIdNumber());
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                ResultSet keys = stmt.getGeneratedKeys();
                if (keys.next()) {
                    guest.setGuestId(keys.getInt(1));
                }
                return true;
            }
            return false;
        }
    }

    public Guest getGuestById(int guestId) throws SQLException {
        String query = "SELECT * FROM guests WHERE guest_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, guestId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSet(rs);
            }
        }
        return null;
    }

    public List<Guest> getAllGuests() throws SQLException {
        List<Guest> guests = new ArrayList<>();
        String query = "SELECT * FROM guests ORDER BY name";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                guests.add(mapResultSet(rs));
            }
        }
        return guests;
    }

    public List<Guest> searchGuests(String keyword) throws SQLException {
        List<Guest> guests = new ArrayList<>();
        String query = "SELECT * FROM guests WHERE name LIKE ? OR contact LIKE ? OR email LIKE ? OR id_number LIKE ? ORDER BY name";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            String search = "%" + keyword + "%";
            stmt.setString(1, search);
            stmt.setString(2, search);
            stmt.setString(3, search);
            stmt.setString(4, search);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                guests.add(mapResultSet(rs));
            }
        }
        return guests;
    }

    public boolean updateGuest(Guest guest) throws SQLException {
        String query = "UPDATE guests SET name = ?, address = ?, contact = ?, email = ?, id_number = ? WHERE guest_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, guest.getName());
            stmt.setString(2, guest.getAddress());
            stmt.setString(3, guest.getContact());
            stmt.setString(4, guest.getEmail());
            stmt.setString(5, guest.getIdNumber());
            stmt.setInt(6, guest.getGuestId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteGuest(int guestId) throws SQLException {
        String query = "DELETE FROM guests WHERE guest_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, guestId);
            return stmt.executeUpdate() > 0;
        }
    }
}

