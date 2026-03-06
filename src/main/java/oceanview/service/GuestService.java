package oceanview.service;

import java.sql.SQLException;
import java.util.List;

import oceanview.dao.GuestDAO;
import oceanview.model.Guest;

/**
 * Service class for Guest-related operations.
 * Implements Singleton design pattern.
 */
public class GuestService {

    private static GuestService instance;
    private GuestDAO guestDAO;

    private GuestService() {
        this.guestDAO = new GuestDAO();
    }

    public static GuestService getInstance() {
        if (instance == null) {
            synchronized (GuestService.class) {
                if (instance == null) {
                    instance = new GuestService();
                }
            }
        }
        return instance;
    }

    public boolean addGuest(Guest guest) throws SQLException {
        return guestDAO.addGuest(guest);
    }

    public Guest getGuestById(int guestId) throws SQLException {
        return guestDAO.getGuestById(guestId);
    }

    public List<Guest> getAllGuests() throws SQLException {
        return guestDAO.getAllGuests();
    }

    public List<Guest> searchGuests(String keyword) throws SQLException {
        return guestDAO.searchGuests(keyword);
    }

    public boolean updateGuest(Guest guest) throws SQLException {
        return guestDAO.updateGuest(guest);
    }

    public boolean deleteGuest(int guestId) throws SQLException {
        return guestDAO.deleteGuest(guestId);
    }
}

