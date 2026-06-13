package Models;

public class Venue {
    private int venueId;
    private String venueName;
    private int seatingCapacity;
    private String venueType;

    public Venue(int venueId,
                 String venueName,
                 int seatingCapacity,
                 String venueType) {

        this.venueId = venueId;
        this.venueName = venueName;
        this.seatingCapacity = seatingCapacity;
        this.venueType = venueType;
    }

    public void display() {
        System.out.println("Venue ID: " + venueId);
        System.out.println("Venue: " + venueName);
        System.out.println("Capacity: " + seatingCapacity);
        System.out.println("Type: " + venueType);
    }
}