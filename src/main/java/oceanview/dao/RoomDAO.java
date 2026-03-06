package oceanview.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import oceanview.model.Room;

/**
 * Data Access Object for Room entity.
 * Handles all database operations related to rooms.
 */
public class RoomDAO {

    private Room mapResultSet(ResultSet rs) throws SQLException {
        Room room = new Room();
        room.setRoomId(rs.getInt("room_id"));
        room.setRoomNumber(rs.getString("room_number"));
        room.setTypeId(rs.getInt("type_id"));
        room.setFloor(rs.getInt("floor"));
        room.setStatus(rs.getString("status"));
        room.setDescription(rs.getString("description"));
        room.setCreatedAt(rs.getTimestamp("created_at"));
        room.setUpdatedAt(rs.getTimestamp("updated_at"));
        // Try to get joined fields
        try {
            room.setTypeName(rs.getString("type_name"));
            room.setRatePerNight(rs.getDouble("rate_per_night"));
        } catch (SQLException e) {
            // Joined fields not available
        }
        return room;
    }

    public boolean addRoom(Room room) throws SQLException {
        String query = "INSERT INTO rooms (room_number, type_id, floor, status, description) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, room.getRoomNumber());
            stmt.setInt(2, room.getTypeId());
            stmt.setInt(3, room.getFloor());
            stmt.setString(4, room.getStatus() != null ? room.getStatus() : "available");
            stmt.setString(5, room.getDescription());
            return stmt.executeUpdate() > 0;
        }
    }

    public Room getRoomById(int roomId) throws SQLException {
        String query = "SELECT r.*, rt.type_name, rt.rate_per_night FROM rooms r JOIN room_types rt ON r.type_id = rt.type_id WHERE r.room_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, roomId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSet(rs);
            }
        }
        return null;
    }

    public Room getRoomByNumber(String roomNumber) throws SQLException {
        String query = "SELECT r.*, rt.type_name, rt.rate_per_night FROM rooms r JOIN room_types rt ON r.type_id = rt.type_id WHERE r.room_number = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, roomNumber);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSet(rs);
            }
        }
        return null;
    }

    public List<Room> getAllRooms() throws SQLException {
        List<Room> rooms = new ArrayList<>();
        String query = "SELECT r.*, rt.type_name, rt.rate_per_night FROM rooms r JOIN room_types rt ON r.type_id = rt.type_id ORDER BY r.room_number";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                rooms.add(mapResultSet(rs));
            }
        }
        return rooms;
    }

    public List<Room> getAvailableRooms() throws SQLException {
        List<Room> rooms = new ArrayList<>();
        String query = "SELECT r.*, rt.type_name, rt.rate_per_night FROM rooms r JOIN room_types rt ON r.type_id = rt.type_id WHERE r.status = 'available' ORDER BY r.room_number";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                rooms.add(mapResultSet(rs));
            }
        }
        return rooms;
    }

    public List<Room> getRoomsByType(int typeId) throws SQLException {
        List<Room> rooms = new ArrayList<>();
        String query = "SELECT r.*, rt.type_name, rt.rate_per_night FROM rooms r JOIN room_types rt ON r.type_id = rt.type_id WHERE r.type_id = ? ORDER BY r.room_number";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, typeId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                rooms.add(mapResultSet(rs));
            }
        }
        return rooms;
    }

    public boolean updateRoom(Room room) throws SQLException {
        String query = "UPDATE rooms SET room_number = ?, type_id = ?, floor = ?, status = ?, description = ? WHERE room_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, room.getRoomNumber());
            stmt.setInt(2, room.getTypeId());
            stmt.setInt(3, room.getFloor());
            stmt.setString(4, room.getStatus());
            stmt.setString(5, room.getDescription());
            stmt.setInt(6, room.getRoomId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean updateRoomStatus(int roomId, String status) throws SQLException {
        String query = "UPDATE rooms SET status = ? WHERE room_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, status);
            stmt.setInt(2, roomId);
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteRoom(int roomId) throws SQLException {
        String query = "DELETE FROM rooms WHERE room_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, roomId);
            return stmt.executeUpdate() > 0;
        }
    }

    public int countByStatus(String status) throws SQLException {
        String query = "SELECT COUNT(*) FROM rooms WHERE status = ?";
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
        String query = "SELECT COUNT(*) FROM rooms";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }
}

