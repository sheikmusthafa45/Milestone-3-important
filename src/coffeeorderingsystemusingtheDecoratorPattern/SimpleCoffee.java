package coffeeorderingsystemusingtheDecoratorPattern;

//Concrete Component
class SimpleCoffee implements Coffee {
	@Override
	public String getDescription() {
		return "Simple Coffee";
	}
	@Override
	public double getCost() {
		return 2.0;
	}
}
