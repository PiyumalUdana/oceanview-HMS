package oceanview.service;

import java.sql.SQLException;
import java.util.List;

import oceanview.dao.ReservationDAO;
import oceanview.dao.RoomDAO;
import oceanview.model.Reservation;

/**
 * Service class for Reservation-related operations.
 * Implements Singleton design pattern.
 * Handles reservation lifecycle: create, check-in, check-out, cancel.
 */
public class ReservationService {

    private static ReservationService instance;
    private ReservationDAO reservationDAO;
    private RoomDAO roomDAO;

    private ReservationService() {
        this.reservationDAO = new ReservationDAO();
        this.roomDAO = new RoomDAO();
    }

    public static ReservationService getInstance() {
        if (instance == null) {
            synchronized (ReservationService.class) {
                if (instance == null) {
                    instance = new ReservationService();
                }
            }
        }
        return instance;
    }

    public String generateReservationNumber() throws SQLException {
        return reservationDAO.generateReservationNumber();
    }

    public boolean createReservation(Reservation reservation) throws SQLException {
        if (reservation.getReservationNumber() == null || reservation.getReservationNumber().isEmpty()) {
            reservation.setReservationNumber(generateReservationNumber());
        }
        reservation.setStatus("confirmed");
        return reservationDAO.addReservation(reservation);
    }

    public Reservation getReservationById(int reservationId) throws SQLException {
        return reservationDAO.getReservationById(reservationId);
    }

    public Reservation getReservationByNumber(String reservationNumber) throws SQLException {
        return reservationDAO.getReservationByNumber(reservationNumber);
    }

    public List<Reservation> getAllReservations() throws SQLException {
        return reservationDAO.getAllReservations();
    }

    public List<Reservation> getReservationsByStatus(String status) throws SQLException {
        return reservationDAO.getReservationsByStatus(status);
    }

    public List<Reservation> searchReservations(String keyword) throws SQLException {
        return reservationDAO.searchReservations(keyword);
    }

    public boolean updateReservation(Reservation reservation) throws SQLException {
        return reservationDAO.updateReservation(reservation);
    }

    /**
     * Check-in a guest: update reservation status and room status
     */
    public boolean checkIn(int reservationId) throws SQLException {
        Reservation reservation = reservationDAO.getReservationById(reservationId);
        if (reservation == null || !"confirmed".equals(reservation.getStatus())) {
            return false;
        }
        boolean updated = reservationDAO.updateReservationStatus(reservationId, "checked_in");
        if (updated) {
            roomDAO.updateRoomStatus(reservation.getRoomId(), "occupied");
        }
        return updated;
    }

    /**
     * Check-out a guest: update reservation status and room status
     */
    public boolean checkOut(int reservationId) throws SQLException {
        Reservation reservation = reservationDAO.getReservationById(reservationId);
        if (reservation == null || !"checked_in".equals(reservation.getStatus())) {
            return false;
        }
        boolean updated = reservationDAO.updateReservationStatus(reservationId, "checked_out");
        if (updated) {
            roomDAO.updateRoomStatus(reservation.getRoomId(), "available");
        }
        return updated;
    }

    /**
     * Cancel a reservation: update reservation status and room status
     */
    public boolean cancelReservation(int reservationId) throws SQLException {
        Reservation reservation = reservationDAO.getReservationById(reservationId);
        if (reservation == null) {
            return false;
        }
        if ("checked_out".equals(reservation.getStatus())) {
            return false;
        }
        boolean updated = reservationDAO.updateReservationStatus(reservationId, "cancelled");
        if (updated && "checked_in".equals(reservation.getStatus())) {
            roomDAO.updateRoomStatus(reservation.getRoomId(), "available");
        }
        return updated;
    }

    public boolean deleteReservation(int reservationId) throws SQLException {
        return reservationDAO.deleteReservation(reservationId);
    }

    public int countByStatus(String status) throws SQLException {
        return reservationDAO.countByStatus(status);
    }

    public int countAll() throws SQLException {
        return reservationDAO.countAll();
    }

    public List<Reservation> getTodayCheckIns() throws SQLException {
        return reservationDAO.getTodayCheckIns();
    }

    public List<Reservation> getTodayCheckOuts() throws SQLException {
        return reservationDAO.getTodayCheckOuts();
    }
}

