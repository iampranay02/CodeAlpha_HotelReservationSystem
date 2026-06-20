import java.util.Scanner;
public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        HotelManager manager = new HotelManager();

        System.out.println("=====================================================");
        System.out.println("               HOTEL RESERVATION SYSTEM              ");
        System.out.println("=====================================================");
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readChoice();

            switch (choice) {
                case 1:
                    handleSearchRooms(manager);
                    break;
                case 2:
                    handleBookRoom(manager);
                    break;
                case 3:
                    handleCancelBooking(manager);
                    break;
                case 4:
                    handleViewBooking(manager);
                    break;
                case 5:
                    manager.viewAllBookings();
                    break;
                case 6:
                    System.out.println("\nThank you for using Hotel Reservation System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\nInvalid choice. Please enter a number between 1 and 6.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n----------------- MAIN MENU -----------------");
        System.out.println("1. Search Available Rooms");
        System.out.println("2. Book a Room");
        System.out.println("3. Cancel Reservation");
        System.out.println("4. View Booking Details");
        System.out.println("5. View All Bookings");
        System.out.println("6. Exit");
        System.out.println("---------------------------------------------");
        System.out.print("Enter your choice (1-6): ");
    }

    private static int readChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void handleSearchRooms(HotelManager manager) {
        System.out.println("\n--- Search Available Rooms ---");
        System.out.println("Filter by type? (Standard / Deluxe / Suite)");
        System.out.print("Press Enter to show all, or type a room type: ");
        String filter = scanner.nextLine().trim();
        manager.searchAvailableRooms(filter);
    }

    private static void handleBookRoom(HotelManager manager) {
        System.out.println("\n--- Book a Room ---");

        System.out.println("Available rooms:");
        manager.searchAvailableRooms("");

        System.out.print("Enter Room Number to book: ");
        int roomNumber;
        try {
            roomNumber = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid room number. Operation cancelled.");
            return;
        }

        System.out.print("Enter Guest Name: ");
        String guestName = scanner.nextLine().trim();
        if (guestName.isEmpty()) {
            System.out.println("Guest name cannot be empty. Operation cancelled.");
            return;
        }

        System.out.print("Enter Check-In Date (e.g. 2024-07-01): ");
        String checkIn = scanner.nextLine().trim();

        System.out.print("Enter Check-Out Date (e.g. 2024-07-05): ");
        String checkOut = scanner.nextLine().trim();

        System.out.print("Enter Number of Nights: ");
        int nights;
        try {
            nights = Integer.parseInt(scanner.nextLine().trim());
            if (nights <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("Invalid number of nights. Operation cancelled.");
            return;
        }

        Booking booking = manager.bookRoom(roomNumber, guestName,
                                           checkIn, checkOut, nights);
        if (booking != null) {
            // Payment simulation: print the receipt
            System.out.println("\nPayment successful!");
            booking.printDetails();
        }
    }

    private static void handleCancelBooking(HotelManager manager) {
        System.out.println("\n--- Cancel Reservation ---");
        System.out.print("Enter Booking ID to cancel: ");
        String bookingId = scanner.nextLine().trim();

        if (bookingId.isEmpty()) {
            System.out.println("Booking ID cannot be empty. Operation cancelled.");
            return;
        }

        Booking existing = manager.findBooking(bookingId);
        if (existing == null) {
            System.out.println("No booking found with ID: " + bookingId);
            return;
        }

        existing.printDetails();
        System.out.print("Are you sure you want to cancel this booking? (y/n): ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("y")) {
            boolean success = manager.cancelBooking(bookingId);
            if (success) {
                System.out.println("Booking cancelled successfully. Room is now available.");
            }
        } else {
            System.out.println("Cancellation aborted.");
        }
    }

    private static void handleViewBooking(HotelManager manager) {
        System.out.println("\n--- View Booking Details ---");
        System.out.print("Enter Booking ID: ");
        String bookingId = scanner.nextLine().trim();

        Booking booking = manager.findBooking(bookingId);
        if (booking == null) {
            System.out.println("No booking found with ID: " + bookingId);
        } else {
            booking.printDetails();
        }
    }
}
