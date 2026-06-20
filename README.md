# Hotel Reservation System

A menu-driven, console-based **Hotel Reservation System** built in core Java, developed for **CodeAlpha Internship — Task 4**.

---

## Features

| # | Feature |
|---|---------|
| 1 | **Search Available Rooms** — View all available rooms, optionally filtered by type (Standard, Deluxe, Suite) |
| 2 | **Book a Room** — Enter guest name, dates, and nights; payment is simulated and a confirmation receipt is printed |
| 3 | **Cancel Reservation** — Cancel any booking by Booking ID; the room becomes available again automatically |
| 4 | **View Booking Details** — Look up a single booking's full details by Booking ID |
| 5 | **View All Bookings** — See a summary table of all current reservations |

### Room Categories

| Type     | Rooms       | Price/Night |
|----------|-------------|-------------|
| Standard | 101-104     | Rs. 2,000   |
| Deluxe   | 201-203     | Rs. 4,000   |
| Suite    | 301-302     | Rs. 8,000   |

### Payment Simulation

Total amount is automatically calculated as **Price per Night × Number of Nights** and printed on the booking confirmation receipt.

### Data Persistence

Room availability and all bookings are saved to `data/rooms.csv` and `data/bookings.csv` after every operation, and reloaded automatically on startup.

---

## Project Structure

```
HotelReservationSystem/
├── src/
│   ├── Room.java           # Room model (number, type, price, availability)
│   ├── Booking.java        # Booking model (guest, room, dates, payment)
│   ├── HotelManager.java   # Business logic (search, book, cancel, view)
│   ├── FileManager.java    # File I/O for rooms and bookings CSV files
│   └── Main.java           # Entry point — console menu
├── data/
│   ├── rooms.csv           # Auto-generated on first run
│   └── bookings.csv        # Auto-generated on first run
├── .gitignore
└── README.md
```

---

## How to Run

```bash
javac -d bin src/*.java
java -cp bin Main
```

### VS Code
1. Install the **Extension Pack for Java**.
2. Open the `HotelReservationSystem` folder.
3. Open `src/Main.java` and click **Run Java**.

### IntelliJ IDEA
1. Open the folder as a project.
2. Mark `src` as Sources Root.
3. Run `Main.java`.

---

## Requirements

- Java JDK 8 or later
- No external libraries — pure Java Standard Library only

---

## Author

Developed as part of the **CodeAlpha Java Programming Internship — Task 4: Hotel Reservation System**.
