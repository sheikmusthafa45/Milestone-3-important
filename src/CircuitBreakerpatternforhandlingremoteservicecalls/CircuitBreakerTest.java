package CircuitBreakerpatternforhandlingremoteservicecalls;

// Test
public class CircuitBreakerTest {
	public static void main(String[] args) {
		CircuitBreaker breaker = new CircuitBreaker(3, 1000);
		// Simulate service calls
		for (int i = 0; i < 5; i++) {
			try {
				breaker.execute(() -> {
					// Simulate service call
					if (Math.random() < 0.7) throw new RuntimeException("Service failed");
					return "Success";
				});
			} catch (Exception e) {
				System.out.println("Call failed: " + e.getMessage());
			}
			System.out.println("Circuit state: " + breaker.getState());
		}
	}
}
