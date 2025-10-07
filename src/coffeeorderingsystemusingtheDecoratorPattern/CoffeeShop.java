package coffeeorderingsystemusingtheDecoratorPattern;

//Test
public class CoffeeShop {
	public static void main(String[] args) {
		Coffee coffee = new SimpleCoffee();
		coffee = new Milk(coffee);
		coffee = new Sugar(coffee);
		System.out.println("Description: " + coffee.getDescription());
		System.out.println("Cost: $" + coffee.getCost());
	}
}