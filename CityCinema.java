package sp25_bcs_004;
//File : CityCinema.java
public class CityCinema {
    private String cityName;
    private Cinema[] cinemas;
    private int cinemaCount;
    public CityCinema(String cityName) {
        this.cityName = cityName;
        this.cinemas = new Cinema[5];
        this.cinemaCount = 0;
    }
    public void addCinema(Cinema cinema) {
        if (cinemaCount >= cinemas.length) {
            growCinemaArray();
        }
        cinemas[cinemaCount++] = cinema;
    }   
    private void growCinemaArray() {
        Cinema[] newCinemas = new Cinema[cinemas.length * 2];
        for (int i = 0; i < cinemas.length; i++) {
            newCinemas[i] = cinemas[i];
        }
        cinemas = newCinemas;
    }
    public void display() {
        System.out.println("== CITY: " + cityName + " | All Cinema Layouts ==");
        for (int i = 0; i < cinemaCount; i++) {
            cinemas[i].display();
        }
    }
    
    public boolean bookSeat(int cinemaIndex, int screenIndex, String seatId) {
        if (cinemaIndex >= 0 && cinemaIndex < cinemaCount) {
            return cinemas[cinemaIndex].bookSeat(screenIndex, seatId);
        }
        return false;
    }
    
    public boolean cancelSeat(int cinemaIndex, int screenIndex, String seatId) {
        if (cinemaIndex >= 0 && cinemaIndex < cinemaCount) {
            return cinemas[cinemaIndex].cancelSeat(screenIndex, seatId);
        }
        return false;
    }
    
    public String findFirstAvailableVIP() {
        for (int i = 0; i < cinemaCount; i++) {
            Cinema cinema = cinemas[i];
            for (int j = 0; j < cinema.getScreenCount(); j++) {
                Screen screen = cinema.getScreen(j);
                Seat vipSeat = screen.findFirstAvailable(Seat.SeatType.VIP);
                if (vipSeat != null) {
                    return String.format("%s > %s > Seat %s (VIP, %.2f PKR)", 
                                      cinema.getName(), screen.getScreenName(), 
                                      vipSeat.getId(), vipSeat.getPrice());
                }
            }
        }
        return "No available VIP seats found";
    }
    
    public void preloadData() {
        Cinema cinema1 = new Cinema("Atrium Saddar", 3);
        Cinema cinema2 = new Cinema("Nueplex DHA", 2);
        addCinema(cinema1);
        addCinema(cinema2);
    }
    
    public String getCityName() { return cityName; }
}