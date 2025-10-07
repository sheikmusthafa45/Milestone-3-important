package paymentprocessingsystemusingtheStrategyPattern;

class PayPalPayment implements PaymentStrategy {
	private String email;
	private String password;
	public PayPalPayment(String email, String password) {
		this.email = email;
		this.password = password;
	}
	@Override
	public boolean pay(double amount) {
		// PayPal payment logic
		System.out.println("Paid " + amount + " using PayPal");
		return true;
	}
}
