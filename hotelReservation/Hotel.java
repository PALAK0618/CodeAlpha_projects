package hotelReservation;
import java.util.ArrayList;

public class Hotel {

    private ArrayList<Room> rooms;
    private ArrayList<Reservation> reservations;

    public Hotel() {

        rooms = new ArrayList<>();
        reservations = new ArrayList<>();

        rooms.add(new StandardRoom(101));
        rooms.add(new StandardRoom(102));

        rooms.add(new DeluxeRoom(201));
        rooms.add(new DeluxeRoom(202));

        rooms.add(new SuiteRoom(301));
    }

    public void showAvailableRooms() {

        System.out.println("\nAvailable Rooms");

        for(Room room : rooms) {

            if(room.isAvailable()) {

                System.out.println(
                        room.getRoomNumber() +
                        " | " +
                        room.getRoomType() +
                        " | ₹" +
                        room.getPrice()
                );
            }
        }
    }

    public void bookRoom(String name, int roomNumber) {

        for(Room room : rooms) {

            if(room.getRoomNumber() == roomNumber
                    && room.isAvailable()) {

                System.out.println(
                        "\nPayment Successful: ₹" +
                        room.getPrice());

                room.bookRoom();

                Reservation reservation =
                        new Reservation(name, room);

                reservations.add(reservation);

                FileManager.saveBooking(reservation);

                System.out.println("Booking Confirmed");

                return;
            }
        }

        System.out.println("Room unavailable.");
    }

    public void cancelReservation(int roomNumber) {

        for(Reservation r : reservations) {

            if(r.getRoom().getRoomNumber() == roomNumber) {

                r.getRoom().cancelRoom();

                reservations.remove(r);

                System.out.println("Reservation Cancelled");

                return;
            }
        }

        System.out.println("Reservation not found.");
    }

    public void viewBookings() {

        System.out.println("\nBooking Details");

        if(reservations.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for(Reservation r : reservations) {
            System.out.println(r);
        }
    }
}

