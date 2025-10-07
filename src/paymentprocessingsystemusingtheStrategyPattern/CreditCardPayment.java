package paymentprocessingsystemusingtheStrategyPattern;

// Concrete Payment Strategies
class CreditCardPayment implements PaymentStrategy {
	private String cardNumber;
	private String cvv;
	private String expiryDate;
	public CreditCardPayment(String cardNumber, String cvv, String expiryDate) {
		this.cardNumber = cardNumber;
		this.cvv = cvv;
		this.expiryDate = expiryDate;
	}
	@Override
	public boolean pay(double amount) {
		// Credit card payment logic
		System.out.println("Paid " + amount + " using Credit Card");
		return true;
	}
}