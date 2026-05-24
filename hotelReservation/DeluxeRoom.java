package hotelReservation;
 public class DeluxeRoom extends Room {

public DeluxeRoom(int roomNumber) {
     super(roomNumber, 4000);
    }

@Override
public String getRoomType() {
    return "Deluxe";
    }
}

