package payment;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Payment> payments = new ArrayList<>();

        payments.add(new CreditCardPayment("TXN101", 5000));
        payments.add(new UPIPayment("TXN102", 1500));
        payments.add(new NetBankingPayment("TXN103", 3000));

        for (Payment p : payments) {

            System.out.println("--------------------------");

            p.processPayment();
        }
    }
}