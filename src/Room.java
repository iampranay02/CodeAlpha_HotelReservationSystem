/**
 * Room.java
 * ---------------------------------------------------------
 * Represents a single hotel room with a type, price, and
 * availability status.
 *
 * Room types supported: Standard, Deluxe, Suite
 */
public class Room {

    private int roomNumber;
    private String roomType;   // Standard, Deluxe, Suite
    private double pricePerNight;
    private boolean available;

    /**
     * Constructor to create a Room.
     *
     * @param roomNumber    unique room number
     * @param roomType      Standard, Deluxe, or Suite
     * @param pricePerNight nightly price in rupees
     */
    public Room(int roomNumber, String roomType, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.available = true; // All rooms available by default
    }

    // ---------- Getters ----------
    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isAvailable() {
        return available;
    }

    // ---------- Setters ----------
    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Converts this Room to a CSV line for file storage.
     * Format: roomNumber,roomType,pricePerNight,available
     */
    public String toCSV() {
        return roomNumber + "," + roomType + "," + pricePerNight + "," + available;
    }

    /**
     * Recreates a Room object from a CSV line.
     *
     * @param csvLine line from the rooms file
     * @return Room object, or null if malformed
     */
    public static Room fromCSV(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length != 4) return null;
        try {
            int number = Integer.parseInt(parts[0].trim());
            String type = parts[1].trim();
            double price = Double.parseDouble(parts[2].trim());
            boolean avail = Boolean.parseBoolean(parts[3].trim());
            Room room = new Room(number, type, price);
            room.setAvailable(avail);
            return room;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public String toString() {
        return String.format("Room %-4d | %-10s | Rs. %-8.2f | %s",
                roomNumber, roomType, pricePerNight,
                available ? "Available" : "Booked");
    }
}
