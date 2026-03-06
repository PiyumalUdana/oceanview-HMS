package oceanview.model;

import java.sql.Timestamp;

/**
 * Guest model class representing hotel guests at Ocean View Resort.
 */
public class Guest {
    private int guestId;
    private String name;
    private String address;
    private String contact;
    private String email;
    private String idNumber;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public Guest() {
    }

    public Guest(int guestId, String name, String address, String contact, String email, String idNumber) {
        this.guestId = guestId;
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.email = email;
        this.idNumber = idNumber;
    }

    public Guest(String name, String address, String contact, String email, String idNumber) {
        this.name = name;
        this.address = address;
        this.contact = contact;
        this.email = email;
        this.idNumber = idNumber;
    }

    public int getGuestId() { return guestId; }
    public void setGuestId(int guestId) { this.guestId = guestId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getIdNumber() { return idNumber; }
    public void setIdNumber(String idNumber) { this.idNumber = idNumber; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Guest [guestId=" + guestId + ", name=" + name + ", contact=" + contact + "]";
    }
}

