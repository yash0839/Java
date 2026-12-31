package payment;

public class NetBankingPayment extends Payment {

    public NetBankingPayment(String transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    public void processPayment() {
        System.out.println("Processing Net Banking Payment...");
        displayDetails();
        System.out.println("Net Banking Payment Successful!");
    }
}