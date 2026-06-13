package Models;

public class Schedule{
    private int scheduleId;
    private String sessionTitle;
    private String sessionDate;
    private String startTime;
    private String endTime;

    public Schedule(int scheduleId, String sessionTitle, String sessionDate, String startTime, String endTime) {
        this.scheduleId = scheduleId;
        this.sessionTitle = sessionTitle;
        this.sessionDate = sessionDate;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public void display() {
        System.out.println("Schedule ID: " + scheduleId);
        System.out.println("Session: " + sessionTitle);
        System.out.println("Date: " + sessionDate);
        System.out.println(startTime + " - " + endTime);
    }
}