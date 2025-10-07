package SingletonPattern;

//Test class
class p {
	public static void main(String[] args) {
		Singleton instance1 = Singleton.getInstance();
		instance1.setData("Hello");
		Singleton instance2 = Singleton.getInstance();
		System.out.println(instance2.getData()); // Prints "Hello"

		System.out.println(instance1 == instance2); // Prints "true"
	}
}