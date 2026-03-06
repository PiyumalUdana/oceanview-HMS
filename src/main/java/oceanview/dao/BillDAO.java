package oceanview.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import oceanview.model.Bill;

/**
 * Data Access Object for Bill entity.
 * Handles all database operations related to billing after checkout.
 */
public class BillDAO {

    private static final String SELECT_WITH_JOINS =
        "SELECT b.*, r.reservation_number, g.name AS guest_name, g.contact AS guest_contact, " +
        "rm.room_number, rt.type_name AS room_type_name, u.username AS generated_by_username " +
        "FROM bills b " +
        "JOIN reservations r ON b.reservation_id = r.reservation_id " +
        "JOIN guests g ON r.guest_id = g.guest_id " +
        "JOIN rooms rm ON r.room_id = rm.room_id " +
        "JOIN room_types rt ON rm.type_id = rt.type_id " +
        "LEFT JOIN users u ON b.generated_by = u.user_id";

    private Bill mapResultSet(ResultSet rs) throws SQLException {
        Bill bill = new Bill();
        bill.setBillId(rs.getInt("bill_id"));
        bill.setReservationId(rs.getInt("reservation_id"));
        bill.setTotalNights(rs.getInt("total_nights"));
        bill.setRatePerNight(rs.getDouble("rate_per_night"));
        bill.setRoomCharges(rs.getDouble("room_charges"));
        bill.setAdditionalCharges(rs.getDouble("additional_charges"));
        bill.setTaxAmount(rs.getDouble("tax_amount"));
        bill.setTotalAmount(rs.getDouble("total_amount"));
        bill.setBillDate(rs.getTimestamp("bill_date"));
        bill.setStatus(rs.getString("status"));
        bill.setNotes(rs.getString("notes"));
        bill.setGeneratedBy(rs.getInt("generated_by"));
        try {
            bill.setReservationNumber(rs.getString("reservation_number"));
            bill.setGuestName(rs.getString("guest_name"));
            bill.setGuestContact(rs.getString("guest_contact"));
            bill.setRoomNumber(rs.getString("room_number"));
            bill.setRoomTypeName(rs.getString("room_type_name"));
            bill.setGeneratedByUsername(rs.getString("generated_by_username"));
        } catch (SQLException e) {
            // Joined fields not available
        }
        return bill;
    }

    public boolean addBill(Bill bill) throws SQLException {
        String query = "INSERT INTO bills (reservation_id, total_nights, rate_per_night, room_charges, " +
                "additional_charges, tax_amount, total_amount, status, notes, generated_by) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, bill.getReservationId());
            stmt.setInt(2, bill.getTotalNights());
            stmt.setDouble(3, bill.getRatePerNight());
            stmt.setDouble(4, bill.getRoomCharges());
            stmt.setDouble(5, bill.getAdditionalCharges());
            stmt.setDouble(6, bill.getTaxAmount());
            stmt.setDouble(7, bill.getTotalAmount());
            stmt.setString(8, bill.getStatus() != null ? bill.getStatus() : "pending");
            stmt.setString(9, bill.getNotes());
            stmt.setInt(10, bill.getGeneratedBy());
            int rows = stmt.executeUpdate();
            if (rows > 0) {
                ResultSet keys = stmt.getGeneratedKeys();
                if (keys.next()) {
                    bill.setBillId(keys.getInt(1));
                }
                return true;
            }
            return false;
        }
    }

    public Bill getBillById(int billId) throws SQLException {
        String query = SELECT_WITH_JOINS + " WHERE b.bill_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, billId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapResultSet(rs);
            }
        }
        return null;
    }

    public Bill getBillByReservationId(int reservationId) throws SQLException {
        String query = SELECT_WITH_JOINS + " WHERE b.reservation_id = ?";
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

    public List<Bill> getAllBills() throws SQLException {
        List<Bill> bills = new ArrayList<>();
        String query = SELECT_WITH_JOINS + " ORDER BY b.bill_date DESC";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                bills.add(mapResultSet(rs));
            }
        }
        return bills;
    }

    public List<Bill> searchBills(String keyword) throws SQLException {
        List<Bill> bills = new ArrayList<>();
        String query = SELECT_WITH_JOINS + " WHERE r.reservation_number LIKE ? OR g.name LIKE ? OR rm.room_number LIKE ? ORDER BY b.bill_date DESC";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            String search = "%" + keyword + "%";
            stmt.setString(1, search);
            stmt.setString(2, search);
            stmt.setString(3, search);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                bills.add(mapResultSet(rs));
            }
        }
        return bills;
    }

    public boolean updateBillStatus(int billId, String status) throws SQLException {
        String query = "UPDATE bills SET status = ? WHERE bill_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, status);
            stmt.setInt(2, billId);
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteBill(int billId) throws SQLException {
        String query = "DELETE FROM bills WHERE bill_id = ?";
        try (Connection conn = DBConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, billId);
            return stmt.executeUpdate() > 0;
        }
    }

    public double getTotalRevenue() throws SQLException {
        String query = "SELECT IFNULL(SUM(total_amount), 0) FROM bills WHERE status = 'paid'";
        try (Connection conn = DBConnectionFactory.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            if (rs.next()) {
                return rs.getDouble(1);
            }
        }
        return 0;
    }

    public int countAll() throws SQLException {
        String query = "SELECT COUNT(*) FROM bills";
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

