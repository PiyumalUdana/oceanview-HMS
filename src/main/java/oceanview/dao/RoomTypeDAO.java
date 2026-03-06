package oceanview.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import oceanview.model.RoomType;

/**
 * Data Access Object for RoomType entity.
 * Handles all database operations related to room types.
 */
public class RoomTypeDAO {

    private RoomType mapResultSet(ResultSet rs) throws SQLException {
        RoomType rt = new RoomType();
        rt.setTypeId(rs.getInt("type_id"));
        rt.setTypeName(rs.getString("type_name"));
        rt.setDescription(rs.getString("description"));
        rt.setRatePerNight(rs.getDouble("rate_per_night"));
        rt.setMaxCapacity(rs.getInt("max_capacity"));
        rt.setCreatedAt(rs.getTimestamp("created_at"));
        return rt;
    }

    public boolean addRoomType(RoomType roomType) throws SQLException {
        String query = "INSERT INTO room_types (type_name, description, rate_per_night, max_capacity) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, roomType.getTypeName());
            stmt.setString(2, roomType.getDescription());
            stmt.setDouble(3, roomType.getRatePerNight());
            stmt.setInt(4, roomType.getMaxCapacity());
            return stmt.executeUpdate() > 0;
        }
    }

    public RoomType getRoomTypeById(int typeId) throws SQLException {
        String query = "SELECT * FROM room_types WHERE type_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, typeId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSet(rs);
            }
        }
        return null;
    }

    public List<RoomType> getAllRoomTypes() throws SQLException {
        List<RoomType> types = new ArrayList<>();
        String query = "SELECT * FROM room_types ORDER BY type_name";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                types.add(mapResultSet(rs));
            }
        }
        return types;
    }

    public boolean updateRoomType(RoomType roomType) throws SQLException {
        String query = "UPDATE room_types SET type_name = ?, description = ?, rate_per_night = ?, max_capacity = ? WHERE type_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, roomType.getTypeName());
            stmt.setString(2, roomType.getDescription());
            stmt.setDouble(3, roomType.getRatePerNight());
            stmt.setInt(4, roomType.getMaxCapacity());
            stmt.setInt(5, roomType.getTypeId());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteRoomType(int typeId) throws SQLException {
        String query = "DELETE FROM room_types WHERE type_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, typeId);
            return stmt.executeUpdate() > 0;
        }
    }
}

