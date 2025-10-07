package coffeeorderingsystemusingtheDecoratorPattern;

// Concrete Decorators
class Milk extends CoffeeDecorator {
	public Milk(Coffee coffee) {
		super(coffee);
	}
	@Override
	public String getDescription() {
		return decoratedCoffee.getDescription() + ", Milk";
	}
	@Override
	public double getCost() {
		return decoratedCoffee.getCost() + 0.5;
	}
}
