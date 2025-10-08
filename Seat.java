package sp25_bcs_004;
//File : Seat.java
public class Seat {
    public enum SeatType { REGULAR, PREMIUM, VIP, RECLINER }
    
    private String id;
    private SeatType seatType;
    private double price;
    private boolean isAvailable;
    public Seat() {
        this.isAvailable = true;
    }
    public Seat(int row, int col, SeatType seatType, double price) {
        this.id = row + "-" + String.format("%03d", col);
        this.seatType = seatType;
        this.price = price;
        this.isAvailable = true;
    }
    public boolean bookSeat() {
        if (isAvailable) {
            isAvailable = false;
            return true;
        }
        return false;
    }
    public String getId() {
        return id;
    }
    public SeatType getSeatType() {
        return seatType;
    }
    public boolean isAvailable() {
        return isAvailable;
    }
    public double getPrice() {
        return price;
    }
    @Override
    public String toString() {
        return String.format("%s %s %.2f %b", id, seatType, price, isAvailable);
    }
    public boolean cancelBooking() {
        if (!isAvailable) {
            isAvailable = true;
            return true;
        }
        return false;
    }
    public void setSeatType(SeatType seatType) {
        this.seatType = seatType;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}