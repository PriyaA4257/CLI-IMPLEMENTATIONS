package Models;

public class Speaker {
    private int speakerId;
    private String speakerName;
    private String expertise;

    public Speaker(int speakerId, String speakerName, String expertise) {
        this.speakerId = speakerId;
        this.speakerName = speakerName;
        this.expertise = expertise;
    }

    public void display() {
        System.out.println("Speaker ID: " + speakerId);
        System.out.println("Speaker Name: " + speakerName);
        System.out.println("Expertise: " + expertise);
    }
}