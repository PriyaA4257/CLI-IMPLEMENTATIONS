package Main;

import java.util.Scanner;

import Models.*;
import Service.EventService;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EventService service = new EventService();
        while (true) {
            System.out.println("\n EVENT MANAGEMENT SYSTEM ");
            System.out.println("1. Create Event");
            System.out.println("2. Add Venue");
            System.out.println("3. Register Participant");
            System.out.println("4. Add Speaker");
            System.out.println("5. Schedule Session");
            System.out.println("6. Make Payment");
            System.out.println("7. View Events");
            System.out.println("8. View Participants");
            System.out.println("9. View Payments");
            System.out.println("10. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Event ID: ");
                    int eventId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Title: ");
                    String title = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Start Date: ");
                    String startDate = sc.nextLine();

                    System.out.print("Start Time: ");
                    String startTime = sc.nextLine();

                    System.out.print("End Time: ");
                    String endTime = sc.nextLine();

                    System.out.print("Status: ");
                    String status = sc.nextLine();

                    System.out.print("Participant Limit: ");
                    int limit = sc.nextInt();

                    Event event = new Event(
                            eventId,
                            title,
                            category,
                            startDate,
                            startTime,
                            endTime,
                            status,
                            limit
                    );

                    service.createEvent(event);
                    break;

                case 2:

                    System.out.print("Venue ID: ");
                    int venueId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Venue Name: ");
                    String venueName = sc.nextLine();

                    System.out.print("Capacity: ");
                    int capacity = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Venue Type: ");
                    String venueType = sc.nextLine();

                    Venue venue = new Venue(
                            venueId,
                            venueName,
                            capacity,
                            venueType
                    );

                    service.addVenue(venue);
                    break;

                case 3:

                    System.out.print("Participant ID: ");
                    int participantId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Participant Name: ");
                    String participantName = sc.nextLine();

                    System.out.print("Contact: ");
                    String contact = sc.nextLine();

                    Participant participant =
                            new Participant(
                                    participantId,
                                    participantName,
                                    contact
                            );

                    service.registerParticipant(participant);
                    break;

                case 4:

                    System.out.print("Speaker ID: ");
                    int speakerId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Speaker Name: ");
                    String speakerName = sc.nextLine();

                    System.out.print("Expertise: ");
                    String expertise = sc.nextLine();

                    Speaker speaker =
                            new Speaker(
                                    speakerId,
                                    speakerName,
                                    expertise
                            );

                    service.addSpeaker(speaker);
                    break;

                case 5:

                    System.out.print("Schedule ID: ");
                    int scheduleId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Session Title: ");
                    String sessionTitle = sc.nextLine();

                    System.out.print("Session Date: ");
                    String sessionDate = sc.nextLine();

                    System.out.print("Start Time: ");
                    String sTime = sc.nextLine();

                    System.out.print("End Time: ");
                    String eTime = sc.nextLine();

                    Schedule schedule =
                            new Schedule(
                                    scheduleId,
                                    sessionTitle,
                                    sessionDate,
                                    sTime,
                                    eTime
                            );

                    service.scheduleSession(schedule);
                    break;

                case 6:

                    System.out.print("Payment ID: ");
                    int paymentId = sc.nextInt();

                    System.out.print("Amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Payment Date: ");
                    String paymentDate = sc.nextLine();

                    System.out.print("Payment Status: ");
                    String paymentStatus = sc.nextLine();

                    Payment payment = new Payment(paymentId,amount,paymentDate,paymentStatus);
                    service.makePayment(payment);
                    break;

                case 7:
                    service.viewEvents();
                    break;

                case 8:
                    service.viewParticipants();
                    break;

                case 9:
                    service.viewPayments();
                    break;

                case 10:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}