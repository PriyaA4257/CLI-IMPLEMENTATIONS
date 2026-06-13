package Service;

import java.util.ArrayList;

import Models.Event;
import Models.Venue;
import Models.Participant;
import Models.Speaker;
import Models.Schedule;
import Models.Payment;

public class EventService {

    private ArrayList<Event> events = new ArrayList<>();
    private ArrayList<Venue> venues = new ArrayList<>();
    private ArrayList<Participant> participants = new ArrayList<>();
    private ArrayList<Speaker> speakers = new ArrayList<>();
    private ArrayList<Schedule> schedules = new ArrayList<>();
    private ArrayList<Payment> payments = new ArrayList<>();

    public void createEvent(Event event) {
        events.add(event);
        System.out.println("Event created successfully.");
    }
    public void addVenue(Venue venue) {
        venues.add(venue);
        System.out.println("Venue added successfully.");
    }
    public void registerParticipant(Participant participant) {
        participants.add(participant);
        System.out.println("Participant registered successfully.");
    }
    public void addSpeaker(Speaker speaker) {
        speakers.add(speaker);
        System.out.println("Speaker added successfully.");
    }
    public void scheduleSession(Schedule schedule) {
        schedules.add(schedule);
        System.out.println("Session scheduled successfully.");
    }
    public void makePayment(Payment payment) {
        payments.add(payment);
        System.out.println("Payment completed successfully.");
    }
    public void viewEvents() {
        if (events.isEmpty()) {
            System.out.println("No events found.");
            return;
        }
        for (Event e : events) {
            e.display();
        }
    }
    public void viewParticipants() {
        if (participants.isEmpty()) {
            System.out.println("No participants found.");
            return;
        }
        for (Participant p : participants) {
            p.display();
        }
    }
    public void viewPayments() {
        if (payments.isEmpty()) {
            System.out.println("No payments found.");
            return;
        }
        for (Payment p : payments) {
            p.display();
        }
    }
    public void viewVenues() {
        if (venues.isEmpty()) {
            System.out.println("No venues found.");
            return;
        }
        for (Venue v : venues) {
            v.display();
        }
    }
    public void viewSpeakers() {
        if (speakers.isEmpty()) {
            System.out.println("No speakers found.");
            return;
        }
        for (Speaker s : speakers) {
            s.display();
            System.out.println("-------------------");
        }
    }
    public void viewSchedules() {
        if (schedules.isEmpty()) {
            System.out.println("No schedules found.");
            return;
        }
        for (Schedule s : schedules) {
            s.display();
        }
    }
}