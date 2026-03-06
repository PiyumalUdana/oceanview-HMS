package oceanview.service;

import java.sql.SQLException;
import java.util.List;

import oceanview.dao.BillDAO;
import oceanview.dao.ReservationDAO;
import oceanview.dao.RoomDAO;
import oceanview.model.Bill;
import oceanview.model.Reservation;
import oceanview.model.Room;

/**
 * Service class for Bill-related operations.
 * Implements Singleton design pattern.
 * Handles bill generation after checkout, bill history, and search.
 */
public class BillService {

    private static BillService instance;
    private BillDAO billDAO;
    private ReservationDAO reservationDAO;
    private RoomDAO roomDAO;

    private BillService() {
        this.billDAO = new BillDAO();
        this.reservationDAO = new ReservationDAO();
        this.roomDAO = new RoomDAO();
    }

    public static BillService getInstance() {
        if (instance == null) {
            synchronized (BillService.class) {
                if (instance == null) {
                    instance = new BillService();
                }
            }
        }
        return instance;
    }

    /**
     * Generate a bill for a checked-out reservation.
     * Calculates: nights x rate + additional charges + 10% tax.
     */
    public Bill generateBill(int reservationId, double additionalCharges, String notes, int generatedBy) throws SQLException {
        Bill existingBill = billDAO.getBillByReservationId(reservationId);
        if (existingBill != null) {
            return existingBill;
        }

        Reservation reservation = reservationDAO.getReservationById(reservationId);
        if (reservation == null) {
            throw new SQLException("Reservation not found");
        }

        Room room = roomDAO.getRoomById(reservation.getRoomId());
        if (room == null) {
            throw new SQLException("Room not found");
        }

        long nights = reservation.getNights();
        if (nights <= 0) nights = 1;

        double ratePerNight = room.getRatePerNight();
        double roomCharges = nights * ratePerNight;
        double taxAmount = (roomCharges + additionalCharges) * 0.10;
        double totalAmount = roomCharges + additionalCharges + taxAmount;

        Bill bill = new Bill();
        bill.setReservationId(reservationId);
        bill.setTotalNights((int) nights);
        bill.setRatePerNight(ratePerNight);
        bill.setRoomCharges(roomCharges);
        bill.setAdditionalCharges(additionalCharges);
        bill.setTaxAmount(taxAmount);
        bill.setTotalAmount(totalAmount);
        bill.setStatus("pending");
        bill.setNotes(notes);
        bill.setGeneratedBy(generatedBy);

        billDAO.addBill(bill);
        return billDAO.getBillById(bill.getBillId());
    }

    public Bill getBillById(int billId) throws SQLException {
        return billDAO.getBillById(billId);
    }

    public Bill getBillByReservationId(int reservationId) throws SQLException {
        return billDAO.getBillByReservationId(reservationId);
    }

    public List<Bill> getAllBills() throws SQLException {
        return billDAO.getAllBills();
    }

    public List<Bill> searchBills(String keyword) throws SQLException {
        return billDAO.searchBills(keyword);
    }

    public boolean markAsPaid(int billId) throws SQLException {
        return billDAO.updateBillStatus(billId, "paid");
    }

    public boolean deleteBill(int billId) throws SQLException {
        return billDAO.deleteBill(billId);
    }

    public double getTotalRevenue() throws SQLException {
        return billDAO.getTotalRevenue();
    }

    public int countAll() throws SQLException {
        return billDAO.countAll();
    }
}

