import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * FileManager.java
 * ---------------------------------------------------------
 * Handles all file reading and writing for both rooms and bookings.
 * Keeps file I/O completely separate from business logic.
 */
public class FileManager {

    private static final String DATA_FOLDER    = "data";
    private static final String ROOMS_FILE     = DATA_FOLDER + File.separator + "rooms.csv";
    private static final String BOOKINGS_FILE  = DATA_FOLDER + File.separator + "bookings.csv";

    // ==================== ROOMS ====================

    /**
     * Loads all rooms from the rooms CSV file.
     * Returns an empty list if the file doesn't exist yet.
     */
    public ArrayList<Room> loadRooms() {
        ArrayList<Room> rooms = new ArrayList<>();
        File file = new File(ROOMS_FILE);
        if (!file.exists()) {
            ensureFilesExist();
            return rooms;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Room room = Room.fromCSV(line);
                if (room != null) rooms.add(room);
            }
        } catch (IOException e) {
            System.out.println("Error reading rooms file: " + e.getMessage());
        }
        return rooms;
    }

    /**
     * Saves all rooms to the rooms CSV file.
     */
    public void saveRooms(List<Room> rooms) {
        ensureFilesExist();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ROOMS_FILE, false))) {
            for (Room r : rooms) {
                writer.write(r.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving rooms: " + e.getMessage());
        }
    }

    // ==================== BOOKINGS ====================

    /**
     * Loads all bookings from the bookings CSV file.
     */
    public ArrayList<Booking> loadBookings() {
        ArrayList<Booking> bookings = new ArrayList<>();
        File file = new File(BOOKINGS_FILE);
        if (!file.exists()) {
            ensureFilesExist();
            return bookings;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                Booking booking = Booking.fromCSV(line);
                if (booking != null) bookings.add(booking);
            }
        } catch (IOException e) {
            System.out.println("Error reading bookings file: " + e.getMessage());
        }
        return bookings;
    }

    /**
     * Saves all bookings to the bookings CSV file.
     */
    public void saveBookings(List<Booking> bookings) {
        ensureFilesExist();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BOOKINGS_FILE, false))) {
            for (Booking b : bookings) {
                writer.write(b.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }

    /**
     * Ensures the data folder and both CSV files exist before
     * any read/write operation is attempted.
     */
    private void ensureFilesExist() {
        try {
            File folder = new File(DATA_FOLDER);
            if (!folder.exists()) folder.mkdirs();

            File rooms = new File(ROOMS_FILE);
            if (!rooms.exists()) rooms.createNewFile();

            File bookings = new File(BOOKINGS_FILE);
            if (!bookings.exists()) bookings.createNewFile();
        } catch (IOException e) {
            System.out.println("Error creating data files: " + e.getMessage());
        }
    }
}
