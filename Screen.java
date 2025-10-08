package sp25_bcs_004;
//File : Screen.java
public class Screen {
    public static final double P_RICE_PREMIUM = 750.0;
    public static final double P_RICE_RECLINER = 1200.0;
    public static final double P_RICE_VIP = 1000.0;
    public static final double P_RICE_REGULAR = 500.0;
    public static final int DEFAULT_NUM_ROWS = 5;
    private Seat[][] seats;
    private String screenName;
    public Screen() {
        this.screenName = "DefaultScreen";
        int[] defaultLengths = buildDefaultRowLengths(DEFAULT_NUM_ROWS);
        this.seats = new Seat[defaultLengths.length][];
        initializeSeats(defaultLengths);
    }
    public Screen(String screenName) {
        this.screenName = screenName;
        int[] defaultLengths = buildDefaultRowLengths(DEFAULT_NUM_ROWS);
        this.seats = new Seat[defaultLengths.length][];
        initializeSeats(defaultLengths);
    }
    public Screen(String screenName, int[] rowLengths) {
        this.screenName = screenName;
        this.seats = new Seat[rowLengths.length][];
        initializeSeats(rowLengths);
    }
    
    private void initializeSeats(int[] rowLengths) {
        for (int i = 0; i < rowLengths.length; i++) {
            seats[i] = new Seat[rowLengths[i]];
            for (int j = 0; j < rowLengths[i]; j++) {
                Seat.SeatType type;
                double price;
                
                if (i == 0 || i == 1) {
                    type = Seat.SeatType.REGULAR;
                    price = P_RICE_REGULAR;
                } else if (i == 2) {
                    type = Seat.SeatType.PREMIUM;
                    price = P_RICE_PREMIUM;
                } else if (i == 3) {
                    type = Seat.SeatType.VIP;
                    price = P_RICE_VIP;
                } else {
                    type = Seat.SeatType.RECLINER;
                    price = P_RICE_RECLINER;
                }
                
                seats[i][j] = new Seat(i + 1, j + 1, type, price);
            }
        }
    }
    public boolean cancel(int row, int col) {
        checkBounds(row, col);
        return seats[row - 1][col - 1].cancelBooking();
    }
    public boolean book(String seatId) {
        Seat seat = getSeat(seatId);
        return seat != null && seat.bookSeat();
    }
    public void checkRow(int row) {
        if (row < 1 || row > seats.length) {
            throw new IllegalArgumentException("Invalid row: " + row);
        }
    }
    public String getScreenName() {
        return screenName;
    }
    public Seat getSeat(String seatId) {
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                if (seats[i][j].getId().equals(seatId)) {
                    return seats[i][j];
                }
            }
        }
        return null;
    }
    public int getAvailableSeatCount() {
        int count = 0;
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                if (seat.isAvailable()) {
                    count++;
                }
            }
        }
        return count;
    }
    public void setRowType(int row, Seat.SeatType seatType, Double price) {
        checkRow(row);
        for (Seat seat : seats[row - 1]) {
            seat.setSeatType(seatType);
            if (price != null) {
                seat.setPrice(price);
            } else {
                seat.setPrice(priceFor(seatType));
            }
        }
    }
    public void checkBounds(int row, int col) {
        checkRow(row);
        if (col < 1 || col > seats[row - 1].length) {
            throw new IllegalArgumentException("Invalid column: " + col);
        }
    }
    public Seat getSeat(int row, int col) {
        checkBounds(row, col);
        return seats[row - 1][col - 1];
    }
    public boolean book(int row, int col) {
        checkBounds(row, col);
        return seats[row - 1][col - 1].bookSeat();
    }
    public int getTotalSeatCount() {
        int count = 0;
        for (Seat[] row : seats) {
            count += row.length;
        }
        return count;
    }
    public void displayVerbose() {
        System.out.println("== " + screenName + " | Detailed View ==");
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                System.out.println(seats[i][j]);
            }
        }
    }
    public static int[] buildDefaultRowLengths(int numRows) {
        int[] rowLengths = new int[numRows];
        for (int i = 0; i < numRows; i++) {
            rowLengths[i] = i + 10; // 10, 11, 12, 13, 14
        }
        return rowLengths;
    }
    public int getAvailableSeatCount(Seat.SeatType seatType) {
        int count = 0;
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                if (seat.isAvailable() && seat.getSeatType() == seatType) {
                    count++;
                }
            }
        }
        return count;
    }
    public Seat findFirstAvailable(Seat.SeatType seatType) {
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                if (seat.isAvailable() && seat.getSeatType() == seatType) {
                    return seat;
                }
            }
        }
        return null;
    }
    public boolean cancel(String seatId) {
        Seat seat = getSeat(seatId);
        return seat != null && seat.cancelBooking();
    }
    public int getRowLength(int row) {
        checkRow(row);
        return seats[row - 1].length;
    }
    public Seat.SeatType seatTypeFor(int row, int col) {
        checkBounds(row, col);
        return seats[row - 1][col - 1].getSeatType();
    }
    public double priceFor(Seat.SeatType seatType) {
        switch (seatType) {
            case REGULAR: return P_RICE_REGULAR;
            case PREMIUM: return P_RICE_PREMIUM;
            case VIP: return P_RICE_VIP;
            case RECLINER: return P_RICE_RECLINER;
            default: return P_RICE_REGULAR;
        }
    }
    public int getRowCount() {
        return seats.length;
    }
    public Seat[] listAvailable(Seat.SeatType seatType) {
        int count = 0;
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                if (seat.isAvailable() && seat.getSeatType() == seatType) {
                    count++;
                }
            }
        }
        
        Seat[] availableSeats = new Seat[count];
        int index = 0;
        for (Seat[] row : seats) {
            for (Seat seat : row) {
                if (seat.isAvailable() && seat.getSeatType() == seatType) {
                    availableSeats[index++] = seat;
                }
            }
        }
        return availableSeats;
    }
    public void displayLayout() {
        System.out.println("== " + screenName + " | Layout ==");
        System.out.println();
        for (int i = 0; i < seats.length; i++) {
            for (int j = 0; j < seats[i].length; j++) {
                String status = seats[i][j].isAvailable() ? "A" : "B";
                System.out.print("[" + seats[i][j].getId() + ":" + status + "] ");
            }
            System.out.println();
        }
        System.out.println("\nTotal: " + getTotalSeatCount() + ", Available: " + getAvailableSeatCount());
        System.out.println();
    }
}