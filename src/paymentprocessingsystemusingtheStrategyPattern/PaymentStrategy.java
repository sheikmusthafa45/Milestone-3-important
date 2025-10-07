package paymentprocessingsystemusingtheStrategyPattern;

//Payment Strategy Interface
interface PaymentStrategy {
	boolean pay(double amount);
}
