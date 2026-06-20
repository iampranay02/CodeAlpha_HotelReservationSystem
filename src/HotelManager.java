import java.util.ArrayList;

/**
 * HotelManager.java
 * ---------------------------------------------------------
 * Contains all business logic:
 *   - Pre-loading hotel rooms (Standard, Deluxe, Suite)
 *   - Searching available rooms
 *   - Making a reservation (with payment simulation)
 *   - Cancelling a reservation
 *   - Viewing booking details
 */
public class HotelManager {

    private ArrayList<Room>    rooms;
    private ArrayList<Booking> bookings;
    private FileManager        fileManager;

    /**
     * Constructor: loads existing rooms and bookings from file.
     * If no rooms file exists, seeds the hotel with default rooms.
     */
    public HotelManager() {
        this.fileManager = new FileManager();
        this.rooms       = fileManager.loadRooms();
        this.bookings    = fileManager.loadBookings();

        // If rooms list is empty (first run), seed default rooms
        if (rooms.isEmpty()) {
            seedRooms();
            fileManager.saveRooms(rooms);
        }
    }

    /**
     * Seeds the hotel with a fixed set of rooms across three
     * categories: Standard, Deluxe, and Suite.
     */
    private void seedRooms() {
        // Standard rooms (101-104) - Rs. 2000/night
        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Standard", 2000));
        rooms.add(new Room(103, "Standard", 2000));
        rooms.add(new Room(104, "Standard", 2000));

        // Deluxe rooms (201-203) - Rs. 4000/night
        rooms.add(new Room(201, "Deluxe", 4000));
        rooms.add(new Room(202, "Deluxe", 4000));
        rooms.add(new Room(203, "Deluxe", 4000));

        // Suite rooms (301-302) - Rs. 8000/night
        rooms.add(new Room(301, "Suite", 8000));
        rooms.add(new Room(302, "Suite", 8000));
    }

    /**
     * Searches and displays all currently available rooms.
     * Optionally filters by room type if a non-empty type is passed.
     *
     * @param typeFilter "Standard", "Deluxe", "Suite", or "" for all
     */
    public void searchAvailableRooms(String typeFilter) {
        System.out.println("\n------------------------------------------------------");
        System.out.printf("%-6s %-12s %-15s %-10s%n",
                "Room", "Type", "Price/Night", "Status");
        System.out.println("------------------------------------------------------");

        boolean found = false;
        for (Room room : rooms) {
            if (!room.isAvailable()) continue;
            if (!typeFilter.isEmpty() &&
                !room.getRoomType().equalsIgnoreCase(typeFilter)) continue;
            System.out.println(room.toString());
            found = true;
        }

        if (!found) {
            System.out.println("No available rooms found for the selected type.");
        }
        System.out.println("------------------------------------------------------");
    }

    /**
     * Books a room for a guest, simulates payment, saves the booking,
     * and marks the room as unavailable.
     *
     * @param roomNumber room to book
     * @param guestName  guest's name
     * @param checkIn    check-in date string
     * @param checkOut   check-out date string
     * @param nights     number of nights
     * @return the created Booking, or null if room not found/available
     */
    public Booking bookRoom(int roomNumber, String guestName,
                            String checkIn, String checkOut, int nights) {
        Room room = findRoom(roomNumber);

        if (room == null) {
            System.out.println("Room " + roomNumber + " does not exist.");
            return null;
        }
        if (!room.isAvailable()) {
            System.out.println("Room " + roomNumber + " is already booked.");
            return null;
        }

        // Payment simulation: total = price per night x nights
        double totalAmount = room.getPricePerNight() * nights;

        // Generate a simple booking ID
        String bookingId = "BK" + System.currentTimeMillis() % 100000;

        Booking booking = new Booking(bookingId, guestName, roomNumber,
                                      room.getRoomType(), checkIn, checkOut,
                                      nights, totalAmount);

        // Mark room as booked and persist everything
        room.setAvailable(false);
        bookings.add(booking);
        fileManager.saveRooms(rooms);
        fileManager.saveBookings(bookings);

        return booking;
    }

    /**
     * Cancels an existing reservation by booking ID.
     * Frees up the room so it becomes available again.
     *
     * @param bookingId the ID of the booking to cancel
     * @return true if cancelled successfully, false if not found
     */
    public boolean cancelBooking(String bookingId) {
        Booking target = findBooking(bookingId);
        if (target == null) return false;

        // Free the room
        Room room = findRoom(target.getRoomNumber());
        if (room != null) room.setAvailable(true);

        bookings.remove(target);
        fileManager.saveRooms(rooms);
        fileManager.saveBookings(bookings);
        return true;
    }

    /**
     * Finds and returns a booking by its ID, or null if not found.
     *
     * @param bookingId the booking ID to look up
     * @return matching Booking or null
     */
    public Booking findBooking(String bookingId) {
        for (Booking b : bookings) {
            if (b.getBookingId().equalsIgnoreCase(bookingId)) return b;
        }
        return null;
    }

    /**
     * Finds a Room object by room number.
     */
    private Room findRoom(int roomNumber) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber) return r;
        }
        return null;
    }

    /**
     * Prints all current bookings. Used for the "View Bookings" option.
     */
    public void viewAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("\nNo bookings found.");
            return;
        }
        System.out.println("\n-----------------------------------------------------------");
        System.out.printf("%-12s %-20s %-6s %-12s %-12s%n",
                "Booking ID", "Guest", "Room", "Check-In", "Check-Out");
        System.out.println("-----------------------------------------------------------");
        for (Booking b : bookings) {
            System.out.printf("%-12s %-20s %-6d %-12s %-12s%n",
                    b.getBookingId(), b.getGuestName(),
                    b.getRoomNumber(), b.getCheckIn(), b.getCheckOut());
        }
        System.out.println("-----------------------------------------------------------");
    }
}
