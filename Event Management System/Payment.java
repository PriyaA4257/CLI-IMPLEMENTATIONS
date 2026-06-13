package Models;

public class Payment {
    private int paymentId;
    private double amount;
    private String paymentDate;
    private String paymentStatus;

    public Payment(int paymentId, double amount, String paymentDate, String paymentStatus) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentStatus = paymentStatus;
    }

    public void display() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Amount: " + amount);
        System.out.println("Date: " + paymentDate);
        System.out.println("Status: " + paymentStatus);
    }
}