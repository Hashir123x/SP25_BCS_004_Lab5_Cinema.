package sp25_bcs_004;
//File : Cinema.java
public class Cinema {
    private String name;
    private Screen[] screens;
    private int screenCount;
    public Cinema() {
        this.name = "DefaultCinema";
        this.screens = new Screen[5];
        this.screenCount = 0;
    }
    public Cinema(String name, int numScreens) {
        this.name = name;
        this.screens = new Screen[numScreens];
        this.screenCount = numScreens;
        
        for (int i = 0; i < numScreens; i++) {
            screens[i] = new Screen("Screen-" + (i + 1));
        }
    }
    public void display() {
        System.out.println("== CINEMA: " + name + " | Layouts ==");
        for (int i = 0; i < screenCount; i++) {
            screens[i].displayLayout();
        }
    }
    
    public void addScreen(Screen screen) {
        if (screenCount >= screens.length) {
            growScreenArray();
        }
        screens[screenCount++] = screen;
    }
    
    private void growScreenArray() {
        Screen[] newScreens = new Screen[screens.length * 2];
        for (int i = 0; i < screens.length; i++) {
            newScreens[i] = screens[i];
        }
        screens = newScreens;
    }
    
    public boolean bookSeat(int screenIndex, String seatId) {
        if (screenIndex >= 0 && screenIndex < screenCount) {
            return screens[screenIndex].book(seatId);
        }
        return false;
    }
    
    public boolean cancelSeat(int screenIndex, String seatId) {
        if (screenIndex >= 0 && screenIndex < screenCount) {
            return screens[screenIndex].cancel(seatId);
        }
        return false;
    }
    
    public Screen getScreen(int index) {
        if (index >= 0 && index < screenCount) {
            return screens[index];
        }
        return null;
    }
    
    public String getName() { return name; }
    public int getScreenCount() { return screenCount; }
}