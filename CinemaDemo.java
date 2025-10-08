package sp25_bcs_004;
//File : CinemaDemo.java
public class CinemaDemo {
    public static void main(String[] args) {
        System.out.println("=== CINEMA MANAGEMENT SYSTEM DEMO ===\n");
        CityCinema karachi = new CityCinema("Karachi");
        CityCinema lahore = new CityCinema("Lahore");
        karachi.preloadData();
        Cinema cineStarTownship = new Cinema("CineStar Township", 2);
        Cinema cineStarGulberg = new Cinema("CineStar Gulberg", 2);
        lahore.addCinema(cineStarTownship);
        lahore.addCinema(cineStarGulberg);
        karachi.display();
        lahore.display();
        System.out.println("=== TESTING UML METHODS ===");
        Screen testScreen = new Screen();
        System.out.println("1. Testing getScreenName(): " + testScreen.getScreenName());
        System.out.println("2. Testing getRowCount(): " + testScreen.getRowCount());
        System.out.println("3. Testing getRowLength(1): " + testScreen.getRowLength(1));
        System.out.println("4. Testing seatTypeFor(1,1): " + testScreen.seatTypeFor(1, 1));
        System.out.println("5. Testing priceFor(VIP): " + testScreen.priceFor(Seat.SeatType.VIP));
        System.out.println("\n6. Testing booking workflow:");
        System.out.println("   Booking seat 3-007: " + testScreen.book("3-007"));
        System.out.println("   Booking same seat again: " + testScreen.book("3-007"));
        System.out.println("   Cancelling seat 3-007: " + testScreen.cancel("3-007"));
        System.out.println("\n=== DEMO COMPLETED ===");
    }
}