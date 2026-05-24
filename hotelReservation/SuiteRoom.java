package hotelReservation;
public class SuiteRoom extends Room {

public SuiteRoom(int roomNumber) {
        super(roomNumber, 7000);
    }

 @Override
 public String getRoomType() {
        return "Suite";
    }
}

