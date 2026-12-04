package OOP.Encapsulation;

import java.util.Scanner;

public class BankController {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter name");
		String userName = scanner.next();
		System.out.println("Enter account number");
		long accountNumber = scanner.nextLong();
		System.out.println("Enter phone number");
		long phone = scanner.nextLong();
		System.out.println("Enter the pin");
		int pin = scanner.nextInt();
		System.out.println("Enter balance");
		double balance = scanner.nextDouble();   

		Bank bank = new Bank(userName, accountNumber, phone, pin, balance);
		bank.display();

		System.out.println(
				"Enter the type of operation: \n1. Withdraw money \n2. Add money \n3. Change phone \n4. Change pin");
		int choice = scanner.nextInt();

		switch (choice) {
		case 1: {
			System.out.println("Enter account number");
			long accNum = scanner.nextLong();
			System.out.println("Enter the pin");
			int p = scanner.nextInt();
			if (accNum == accountNumber && p == pin) {
				System.out.println("Enter the amount");
				double amount = scanner.nextInt();
				if (amount <= balance) {
					System.out.println("Amount withdrawn");
					bank.setBalance(balance - amount);
					bank.display();
				} else {
					System.out.println("Insufficient funds");
				}
			} else {
				System.out.println("Invaid credentials");
			}
		}
			break;
		case 2: {
			System.out.println("Enter account number");
			long accNum = scanner.nextLong();
			System.out.println("Enter the pin");
			int p = scanner.nextInt();
			if (accNum == accountNumber && p == pin) {
				System.out.println("Enter the amount");
				double amount = scanner.nextInt();
				bank.setBalance(balance + amount);
				bank.display();
			} else {
				System.out.println("Invaid credentials");
			}

		}
			break;
		case 3: {
			System.out.println("Enter account number");
			long accNum = scanner.nextLong();
			System.out.println("Enter old phone number");
			long oldPhone = scanner.nextLong();
			if (accNum == accountNumber && oldPhone == phone) {
				System.out.println("Enter new phone number");
				long newPhone = scanner.nextLong();
				bank.setPhone(newPhone);
				bank.display();
			} else {
				System.out.println("Invaid credentials");
			}
		}
			break;
		case 4: {
			  System.out.println("Enter account number");
	            long accNum = scanner.nextLong();

	            System.out.println("Enter old pin");
	            int oldPin = scanner.nextInt();

	            if (accNum == accountNumber && oldPin == pin) {

	                System.out.println("Enter new pin");
	                int newPin = scanner.nextInt();

	                bank.setPin(newPin);

	                System.out.println("PIN changed successfully");
	                bank.display();

	            } else {
	                System.out.println("Invalid credentials");
	            }
	        }
	        break;

		default: {
			System.out.println("Invalid choice");
		}
		}
	}
}
