package oceanview.service;

import java.sql.SQLException;
import java.util.List;

import oceanview.dao.RoomDAO;
import oceanview.dao.RoomTypeDAO;
import oceanview.model.Room;
import oceanview.model.RoomType;

/**
 * Service class for Room-related operations.
 * Implements Singleton design pattern.
 */
public class RoomService {

    private static RoomService instance;
    private RoomDAO roomDAO;
    private RoomTypeDAO roomTypeDAO;

    private RoomService() {
        this.roomDAO = new RoomDAO();
        this.roomTypeDAO = new RoomTypeDAO();
    }

    public static RoomService getInstance() {
        if (instance == null) {
            synchronized (RoomService.class) {
                if (instance == null) {
                    instance = new RoomService();
                }
            }
        }
        return instance;
    }

    // Room Type operations
    public boolean addRoomType(RoomType roomType) throws SQLException {
        return roomTypeDAO.addRoomType(roomType);
    }

    public RoomType getRoomTypeById(int typeId) throws SQLException {
        return roomTypeDAO.getRoomTypeById(typeId);
    }

    public List<RoomType> getAllRoomTypes() throws SQLException {
        return roomTypeDAO.getAllRoomTypes();
    }

    public boolean updateRoomType(RoomType roomType) throws SQLException {
        return roomTypeDAO.updateRoomType(roomType);
    }

    public boolean deleteRoomType(int typeId) throws SQLException {
        return roomTypeDAO.deleteRoomType(typeId);
    }

    // Room operations
    public boolean addRoom(Room room) throws SQLException {
        return roomDAO.addRoom(room);
    }

    public Room getRoomById(int roomId) throws SQLException {
        return roomDAO.getRoomById(roomId);
    }

    public Room getRoomByNumber(String roomNumber) throws SQLException {
        return roomDAO.getRoomByNumber(roomNumber);
    }

    public List<Room> getAllRooms() throws SQLException {
        return roomDAO.getAllRooms();
    }

    public List<Room> getAvailableRooms() throws SQLException {
        return roomDAO.getAvailableRooms();
    }

    public List<Room> getRoomsByType(int typeId) throws SQLException {
        return roomDAO.getRoomsByType(typeId);
    }

    public boolean updateRoom(Room room) throws SQLException {
        return roomDAO.updateRoom(room);
    }

    public boolean updateRoomStatus(int roomId, String status) throws SQLException {
        return roomDAO.updateRoomStatus(roomId, status);
    }

    public boolean deleteRoom(int roomId) throws SQLException {
        return roomDAO.deleteRoom(roomId);
    }

    public int countByStatus(String status) throws SQLException {
        return roomDAO.countByStatus(status);
    }

    public int countAllRooms() throws SQLException {
        return roomDAO.countAll();
    }
}

