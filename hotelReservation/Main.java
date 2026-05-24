package hotelReservation;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hotel hotel = new Hotel();

        int choice;

        do {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Reservation");
            System.out.println("4. View Booking Details");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    hotel.showAvailableRooms();
                    break;

                case 2:

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Room Number: ");
                    int roomNo = sc.nextInt();

                    hotel.bookRoom(name, roomNo);

                    break;

                case 3:

                    System.out.print(
                            "Enter Room Number to Cancel: ");

                    int cancelRoom = sc.nextInt();

                    hotel.cancelReservation(cancelRoom);

                    break;

                case 4:

                    hotel.viewBookings();

                    break;

                case 0:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while(choice != 0);

        sc.close();
    }
}

