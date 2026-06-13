package Models;

public class Participant {

    private int participantId;
    private String participantName;
    private String contact;

    public Participant(int participantId, String participantName, String contact) {
        this.participantId = participantId;
        this.participantName = participantName;
        this.contact = contact;
    }

    public void display() {
        System.out.println("Participant ID: " + participantId);
        System.out.println("Name: " + participantName);
        System.out.println("Contact: " + contact);
    }
}