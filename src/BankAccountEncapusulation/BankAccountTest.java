package BankAccountEncapusulation;

//Test class
class BankAccountTest {
	public static void main(String[] args) {
		BankAccount account = new BankAccount("123456", 1000);
		account.deposit(500);
		System.out.println("Balance after deposit: " + account.getBalance());

		boolean withdrawalSuccess = account.withdraw(200);
		System.out.println("Withdrawal successful: " + withdrawalSuccess);
		System.out.println("Final balance: " + account.getBalance());
	}
}