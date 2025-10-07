package paymentprocessingsystemusingtheStrategyPattern;

//Usage
public class PaymentTest {
	public static void main(String[] args) {
		ShoppingCart cart = new ShoppingCart();
		cart.addItem(100);
		cart.addItem(50);
		// Pay with Credit Card
		cart.setPaymentStrategy(new CreditCardPayment("[CREDIT_DEBIT_CARD_NUMBER]", 
				"[CREDIT_DEBIT_CARD_CVV]", "[CREDIT_DEBIT_CARD_EXPIRY]"));
		cart.checkout();
		// Pay with PayPal
		cart.setPaymentStrategy(new PayPalPayment("email@example.com", "password"));
		cart.checkout();
	}
}