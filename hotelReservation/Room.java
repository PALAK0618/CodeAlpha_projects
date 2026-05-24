package hotelReservation;
public abstract class Room {

    protected int roomNumber;
    protected double price;
    protected boolean available;

    public Room(int roomNumber, double price) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void bookRoom() {
        available = false;
    }

    public void cancelRoom() {
        available = true;
    }

    public abstract String getRoomType();
}

