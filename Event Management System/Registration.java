package Models;

public class Registration {

    private int registrationId;
    private String registrationDate;
    private String registrationStatus;

    public Registration(int registrationId, String registrationDate, String registrationStatus) {
        this.registrationId = registrationId;
        this.registrationDate = registrationDate;
        this.registrationStatus = registrationStatus;
    }

    public void display() {
        System.out.println("Registration ID: " + registrationId);
        System.out.println("Date: " + registrationDate);
        System.out.println("Status: " + registrationStatus);
    }
}