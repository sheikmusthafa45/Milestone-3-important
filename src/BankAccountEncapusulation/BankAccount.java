package BankAccountEncapusulation;

public class BankAccount {
	private String accountNumber;
	private double balance;
	private static final double MINIMUM_BALANCE = 100.0;
	public BankAccount(String accountNumber, double initialBalance) {
		if (initialBalance < MINIMUM_BALANCE) {
			throw new IllegalArgumentException("Initial balance must be at least " + 
					MINIMUM_BALANCE);
		}
		this.accountNumber = accountNumber;
		this.balance = initialBalance;
	}
	public double getBalance() {
		return balance;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void deposit(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Deposit amount must be positive");
		}
		balance += amount;
	}
	public boolean withdraw(double amount) {
		if (amount <= 0) {
			throw new IllegalArgumentException("Withdrawal amount must be positive");
		}
		if (balance - amount < MINIMUM_BALANCE) {
			return false;
		}
		balance -= amount;
		return true;
	}
}
