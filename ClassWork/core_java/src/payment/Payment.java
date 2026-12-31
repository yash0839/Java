package payment;

public abstract class Payment {

    protected String transactionId;
    protected double amount;

    public Payment(String transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    public abstract void processPayment();

    public void displayDetails() {
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Amount: ₹" + amount);
    }
}