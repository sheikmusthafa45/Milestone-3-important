package paymentprocessingsystemusingtheStrategyPattern;

// Shopping Cart
class ShoppingCart {
	private PaymentStrategy paymentStrategy;
	private double total;
	public void setPaymentStrategy(PaymentStrategy strategy) {
		this.paymentStrategy = strategy;
	}
	public void addItem(double price) {
		total += price;
	}
	public boolean checkout() {
		return paymentStrategy.pay(total);
	}
}