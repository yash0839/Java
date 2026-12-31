package payment;

public class UPIPayment extends Payment {

    public UPIPayment(String transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI Payment...");
        displayDetails();
        System.out.println("UPI Payment Successful!");
    }
}