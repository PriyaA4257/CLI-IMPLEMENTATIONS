package Models;

public class Event {
    private int eventId;
    private String title;
    private String category;
    private String startDate;
    private String startTime;
    private String endTime;
    private String status;
    private int participantLimit;

    public Event(int eventId, String title, String category, String startDate, String startTime, String endTime, String status, int participantLimit) {
        this.eventId = eventId;
        this.title = title;
        this.category = category;
        this.startDate = startDate;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
        this.participantLimit = participantLimit;
    }

    public void display() {
        System.out.println("Event ID: " + eventId);
        System.out.println("Title: " + title);
        System.out.println("Category: " + category);
        System.out.println("Status: " + status);
        System.out.println("Participant Limit: " + participantLimit);
    }
}