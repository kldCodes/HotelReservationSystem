import java.util.*;

public class Hotel {

    private ArrayList<Room> rooms;
    private ArrayList<Reservation> reservations;

    public Hotel() {
        rooms = new ArrayList<>();
        reservations = new ArrayList<>();

        rooms.add(new Room(101, "Standard", 2000));
        rooms.add(new Room(102, "Deluxe", 4000));
        rooms.add(new Room(103, "Suite", 7000));
    }

    public void showAvailableRooms() {
        System.out.println("\n===== AVAILABLE ROOMS =====");

        for (Room room : rooms) {
            if (!room.isBooked()) {
                System.out.println(room);
            }
        }
    }

    public void bookRoom(int roomNumber, String customerName) {

        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && !room.isBooked()) {

                room.setBooked(true);

                Reservation reservation = new Reservation(customerName, room);
                reservations.add(reservation);

                System.out.println("Payment Successful!");
                System.out.println("Room booked successfully!");
                return;
            }
        }

        System.out.println("Room not available!");
    }

    public void cancelReservation(int roomNumber) {

        for (Reservation reservation : reservations) {
            if (reservation.getRoom().getRoomNumber() == roomNumber) {

                reservation.getRoom().setBooked(false);
                reservations.remove(reservation);

                System.out.println("Reservation cancelled successfully!");
                return;
            }
        }

        System.out.println("Reservation not found!");
    }

    public void showReservations() {
        System.out.println("\n===== RESERVATIONS =====");

        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
    }
}