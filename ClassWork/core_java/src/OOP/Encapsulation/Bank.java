package OOP.Encapsulation;

public class Bank {
	private String bankName = "HDFC Bank";
	private String userName;
	private long accountNumber;
	private long phone;
	private int pin;
	private double balance;

	public Bank() {
		// TODO Auto-generated constructor stub
	}

	public Bank(String userName, long accountNumber, long phone, int pin, double balance) {
		super();
		this.userName = userName;
		this.accountNumber = accountNumber; 
		this.phone = phone;
		this.pin = pin;
		this.balance = balance;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public long getPhone() {
		return phone;
	}

	public void setPhone(long phone) {
		this.phone = phone;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public String getBankName() {
		return bankName;
	}

	public long getAccountNumber() {
		return accountNumber;
	}

	public void display() {
		System.out.println(
				"Bank name: " + bankName + ", User name: " + userName + ", Phone: " + phone + ", Balance: " + balance);
	}
}