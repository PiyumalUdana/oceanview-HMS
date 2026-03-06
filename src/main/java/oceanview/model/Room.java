package oceanview.model;

import java.sql.Timestamp;

/**
 * Room model class representing individual rooms at Ocean View Resort.
 */
public class Room {
    private int roomId;
    private String roomNumber;
    private int typeId;
    private String typeName;
    private double ratePerNight;
    private int floor;
    private String status;
    private String description;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public Room() {
    }

    public Room(int roomId, String roomNumber, int typeId, int floor, String status, String description) {
        this.roomId = roomId;
        this.roomNumber = roomNumber;
        this.typeId = typeId;
        this.floor = floor;
        this.status = status;
        this.description = description;
    }

    public Room(String roomNumber, int typeId, int floor, String status, String description) {
        this.roomNumber = roomNumber;
        this.typeId = typeId;
        this.floor = floor;
        this.status = status;
        this.description = description;
    }

    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public int getTypeId() { return typeId; }
    public void setTypeId(int typeId) { this.typeId = typeId; }

    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }

    public double getRatePerNight() { return ratePerNight; }
    public void setRatePerNight(double ratePerNight) { this.ratePerNight = ratePerNight; }

    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Room [roomId=" + roomId + ", roomNumber=" + roomNumber + ", type=" + typeName + ", status=" + status + "]";
    }
}

