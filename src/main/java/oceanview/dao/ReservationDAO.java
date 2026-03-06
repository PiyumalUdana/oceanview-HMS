package oceanview.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import oceanview.model.Reservation;

/**
 * Data Access Object for Reservation entity.
 * Handles all database operations related to room reservations.
 */
public class ReservationDAO {

    private static final String SELECT_WITH_JOINS =
        "SELECT r.*, g.name AS guest_name, g.contact AS guest_contact, " +
        "rm.room_number, rt.type_name AS room_type_name, rt.rate_per_night, " +
        "u.username AS created_by_username " +
        "FROM reservations r " +
        "JOIN guests g ON r.guest_id = g.guest_id " +
        "JOIN rooms rm ON r.room_id = rm.room_id " +
        "JOIN room_types rt ON rm.type_id = rt.type_id " +
        "LEFT JOIN users u ON r.created_by = u.user_id";

    private Reservation mapResultSet(ResultSet rs) throws SQLException {
        Reservation res = new Reservation();
        res.setReservationId(rs.getInt("reservation_id"));
        res.setReservationNumber(rs.getString("reservation_number"));
        res.setGuestId(rs.getInt("guest_id"));
        res.setRoomId(rs.getInt("room_id"));
        res.setCheckInDate(rs.getDate("check_in_date"));
        res.setCheckOutDate(rs.getDate("check_out_date"));
        res.setStatus(rs.getString("status"));
        res.setNotes(rs.getString("notes"));
        res.setCreatedBy(rs.getInt("created_by"));
        res.setCreatedAt(rs.getTimestamp("created_at"));
        res.setUpdatedAt(rs.getTimestamp("updated_at"));
        // Joined fields
        try {
            res.setGuestName(rs.getString("guest_name"));
            res.setGuestContact(rs.getString("guest_contact"));
            res.setRoomNumber(rs.getString("room_number"));
            res.setRoomTypeName(rs.getString("room_type_name"));
            res.setRatePerNight(rs.getDouble("rate_per_night"));
            res.setCreatedByUsername(rs.getString("created_by_username"));
        } catch (SQLException e) {
            // Joined fields not available
        }
        return res;
    }

    public String generateReservationNumber() throws SQLException {
        String query = "SELECT IFNULL(MAX(reservation_id), 0) + 1 AS next_id FROM reservations";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return String.format("RES%05d", rs.getInt("next_id"));
            }
        }
        return "RES00001";
    }

    public boolean addReservation(Reservation reservation) throws SQLException {
        String query = "INSERT INTO reservations (reservation_number, guest_id, room_id, check_in_date, check_out_date, status, notes, created_by) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, reservation.getReservationNumber());
            stmt.setInt(2, reservation.getGuestId());
            stmt.setInt(3, reservation.getRoomId());
            stmt.setDate(4, reservation.getCheckInDate());
            stmt.setDate(5, reservation.getCheckOutDate());
            stmt.setString(6, reservation.getStatus() != null ? reservation.getStatus() : "confirmed");
            stmt.setString(7, reservation.getNotes());
            stmt.setInt(8, reservation.getCreatedBy());
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                ResultSet keys = stmt.getGeneratedKeys();
                if (keys.next()) {
                    reservation.setReservationId(keys.getInt(1));
                }
                return true;
            }
            return false;
        }
    }

    public Reservation getReservationById(int reservationId) throws SQLException {
        String query = SELECT_WITH_JOINS + " WHERE r.reservation_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, reservationId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSet(rs);
            }
        }
        return null;
    }

    public Reservation getReservationByNumber(String reservationNumber) throws SQLException {
        String query = SELECT_WITH_JOINS + " WHERE r.reservation_number = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, reservationNumber);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSet(rs);
            }
        }
        return null;
    }

    public List<Reservation> getAllReservations() throws SQLException {
        List<Reservation> reservations = new ArrayList<>();
        String query = SELECT_WITH_JOINS + " ORDER BY r.created_at DESC";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                reservations.add(mapResultSet(rs));
            }
        }
        return reservations;
    }

    public List<Reservation> getReservationsByStatus(String status) throws SQLException {
        List<Reservation> reservations = new ArrayList<>();
        String query = SELECT_WITH_JOINS + " WHERE r.status = ? ORDER BY r.check_in_date";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, status);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                reservations.add(mapResultSet(rs));
            }
        }
        return reservations;
    }

    public List<Reservation> searchReservations(String keyword) throws SQLException {
        List<Reservation> reservations = new ArrayList<>();
        String query = SELECT_WITH_JOINS + " WHERE r.reservation_number LIKE ? OR g.name LIKE ? OR g.contact LIKE ? OR rm.room_number LIKE ? ORDER BY r.created_at DESC";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            String search = "%" + keyword + "%";
            stmt.setString(1, search);
            stmt.setString(2, search);
            stmt.setString(3, search);
            stmt.setString(4, search);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                reservations.add(mapResultSet(rs));
            }
        }
        return reservations;
    }

    public boolean updateReservation(Reservation reservation) throws SQLException {
        String query = "UPDATE reservations SET guest_id = ?, room_id = ?, check_in_date = ?, check_out_date = ?, status = ?, notes = ? WHERE reservation_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, reservation.getGuestId());
            stmt.setInt(2, reservation.getRoomId());
            stmt.setDate(3, reservation.getCheckInDate());
            stmt.setDate(4, reservation.getCheckOutDate());
            stmt.setString(5, reservation.getStatus());
            stmt.setString(6, reservation.getNotes());
            stmt.setInt(7, reservation.getReservationId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean updateReservationStatus(int reservationId, String status) throws SQLException {
        String query = "UPDATE reservations SET status = ? WHERE reservation_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, status);
            stmt.setInt(2, reservationId);
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteReservation(int reservationId) throws SQLException {
        String query = "DELETE FROM reservations WHERE reservation_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, reservationId);
            return stmt.executeUpdate() > 0;
        }
    }

    public int countByStatus(String status) throws SQLException {
        String query = "SELECT COUNT(*) FROM reservations WHERE status = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, status);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    public int countAll() throws SQLException {
        String query = "SELECT COUNT(*) FROM reservations";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    public List<Reservation> getTodayCheckIns() throws SQLException {
        List<Reservation> reservations = new ArrayList<>();
        String query = SELECT_WITH_JOINS + " WHERE r.check_in_date = CURDATE() AND r.status = 'confirmed' ORDER BY r.check_in_date";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                reservations.add(mapResultSet(rs));
            }
        }
        return reservations;
    }

    public List<Reservation> getTodayCheckOuts() throws SQLException {
        List<Reservation> reservations = new ArrayList<>();
        String query = SELECT_WITH_JOINS + " WHERE r.check_out_date = CURDATE() AND r.status = 'checked_in' ORDER BY r.check_out_date";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                reservations.add(mapResultSet(rs));
            }
        }
        return reservations;
    }
}

