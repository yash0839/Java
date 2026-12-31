package payment;

public class CreditCardPayment extends Payment {

    public CreditCardPayment(String transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Credit Card Payment...");
        displayDetails();
        System.out.println("Credit Card Payment Successful!");
    }
}