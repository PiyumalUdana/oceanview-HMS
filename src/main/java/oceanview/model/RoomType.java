package oceanview.model;

import java.sql.Timestamp;

/**
 * RoomType model class representing types of rooms available at Ocean View Resort.
 */
public class RoomType {
    private int typeId;
    private String typeName;
    private String description;
    private double ratePerNight;
    private int maxCapacity;
    private Timestamp createdAt;

    public RoomType() {
    }

    public RoomType(int typeId, String typeName, String description, double ratePerNight, int maxCapacity) {
        this.typeId = typeId;
        this.typeName = typeName;
        this.description = description;
        this.ratePerNight = ratePerNight;
        this.maxCapacity = maxCapacity;
    }

    public RoomType(String typeName, String description, double ratePerNight, int maxCapacity) {
        this.typeName = typeName;
        this.description = description;
        this.ratePerNight = ratePerNight;
        this.maxCapacity = maxCapacity;
    }

    public int getTypeId() { return typeId; }
    public void setTypeId(int typeId) { this.typeId = typeId; }

    public String getTypeName() { return typeName; }
    public void setTypeName(String typeName) { this.typeName = typeName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getRatePerNight() { return ratePerNight; }
    public void setRatePerNight(double ratePerNight) { this.ratePerNight = ratePerNight; }

    public int getMaxCapacity() { return maxCapacity; }
    public void setMaxCapacity(int maxCapacity) { this.maxCapacity = maxCapacity; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "RoomType [typeId=" + typeId + ", typeName=" + typeName + ", rate=" + ratePerNight + "]";
    }
}

