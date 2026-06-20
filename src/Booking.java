/**
 * Booking.java
 * ---------------------------------------------------------
 * Represents a single hotel reservation made by a guest.
 * Stores guest name, room number, check-in/check-out dates,
 * number of nights, and the total amount paid (payment simulation).
 */
public class Booking {

    private String bookingId;
    private String guestName;
    private int roomNumber;
    private String roomType;
    private String checkIn;   // stored as plain String e.g. "2024-06-20"
    private String checkOut;
    private int nights;
    private double totalAmount;

    /**
     * Constructor to create a new Booking.
     */
    public Booking(String bookingId, String guestName, int roomNumber,
                   String roomType, String checkIn, String checkOut,
                   int nights, double totalAmount) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.nights = nights;
        this.totalAmount = totalAmount;
    }

    // ---------- Getters ----------
    public String getBookingId() { return bookingId; }
    public String getGuestName() { return guestName; }
    public int getRoomNumber()   { return roomNumber; }
    public String getRoomType()  { return roomType; }
    public String getCheckIn()   { return checkIn; }
    public String getCheckOut()  { return checkOut; }
    public int getNights()       { return nights; }
    public double getTotalAmount() { return totalAmount; }

    /**
     * Converts this Booking to a CSV line for file storage.
     * Format: bookingId,guestName,roomNumber,roomType,checkIn,checkOut,nights,totalAmount
     */
    public String toCSV() {
        return bookingId + "," + guestName + "," + roomNumber + "," +
               roomType + "," + checkIn + "," + checkOut + "," +
               nights + "," + totalAmount;
    }

    /**
     * Recreates a Booking object from a CSV line.
     *
     * @param csvLine line from the bookings file
     * @return Booking object, or null if malformed
     */
    public static Booking fromCSV(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length != 8) return null;
        try {
            String id       = parts[0].trim();
            String guest    = parts[1].trim();
            int roomNum     = Integer.parseInt(parts[2].trim());
            String type     = parts[3].trim();
            String in       = parts[4].trim();
            String out      = parts[5].trim();
            int nights      = Integer.parseInt(parts[6].trim());
            double amount   = Double.parseDouble(parts[7].trim());
            return new Booking(id, guest, roomNum, type, in, out, nights, amount);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Prints a neatly formatted booking receipt / details view.
     */
    public void printDetails() {
        System.out.println("--------------------------------------------");
        System.out.println("          BOOKING CONFIRMATION");
        System.out.println("--------------------------------------------");
        System.out.println("Booking ID   : " + bookingId);
        System.out.println("Guest Name   : " + guestName);
        System.out.println("Room Number  : " + roomNumber);
        System.out.println("Room Type    : " + roomType);
        System.out.println("Check-In     : " + checkIn);
        System.out.println("Check-Out    : " + checkOut);
        System.out.println("Nights       : " + nights);
        System.out.printf("Total Paid   : Rs. %.2f%n", totalAmount);
        System.out.println("--------------------------------------------");
    }
}
