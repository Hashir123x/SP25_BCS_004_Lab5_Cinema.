public class SeatDemo {
    public static void main(String[] args) {
        System.out.println("=== SEAT CLASS DEMONSTRATION ===\n");
        System.out.println("1. Testing Seat() constructor:");
        Seat seat1 = new Seat();
        seat1.setSeatType(Seat.SeatType.REGULAR);
        seat1.setPrice(500.0);
        System.out.println("   " + seat1);
        System.out.println("\n2. Testing Seat(int, int, SeatType, double) constructor:");
        Seat seat2 = new Seat(1, 1, Seat.SeatType.VIP, 1000.0);
        System.out.println("   " + seat2);
        System.out.println("\n3. Testing bookSeat():");
        System.out.println("   Before: " + seat2.isAvailable());
        System.out.println("   Booking: " + seat2.bookSeat());
        System.out.println("   After: " + seat2.isAvailable());
        System.out.println("\n4. Testing cancelBooking():");
        System.out.println("   Cancelling: " + seat2.cancelBooking());
        System.out.println("   After cancellation: " + seat2.isAvailable());
        System.out.println("\n5. Testing getters:");
        System.out.println("   ID: " + seat2.getId());
        System.out.println("   Type: " + seat2.getSeatType());
        System.out.println("   Price: " + seat2.getPrice());
        System.out.println("\n6. Testing toString():");
        System.out.println("   " + seat2.toString());
        System.out.println("\n=== SEAT DEMO COMPLETED ===");
    }
}