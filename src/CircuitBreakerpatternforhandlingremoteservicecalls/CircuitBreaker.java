package CircuitBreakerpatternforhandlingremoteservicecalls;

import java.util.function.Supplier;


class CircuitBreaker {
	private CircuitState state;
	private int failureThreshold;
	private int failureCount;
	private long lastFailureTime;
	private long resetTimeout;
	public CircuitBreaker(int failureThreshold, long resetTimeout) {
		this.state = CircuitState.CLOSED;
		this.failureThreshold = failureThreshold;
		this.resetTimeout = resetTimeout;
		this.failureCount = 0;
		this.lastFailureTime = 0;
	}
	public synchronized <T> T execute(Supplier<T> operation) throws Exception {
		if (shouldAllowExecution()) {
			try {
				T result = operation.get();
				reset();
				return result;
			} catch (Exception e) {
				recordFailure();
				throw e;
			}
		}
		throw new RuntimeException("Circuit Breaker is OPEN");
	}
	private boolean shouldAllowExecution() {
		if (state == CircuitState.CLOSED) {
			return true;
		}
		if (state == CircuitState.OPEN) {
			if (System.currentTimeMillis() - lastFailureTime >= resetTimeout) {
				state = CircuitState.HALF_OPEN;
				return true;
			}
			return false;
		}
		return true; // HALF_OPEN state allows execution
	}
	private void recordFailure() {
		failureCount++;
		lastFailureTime = System.currentTimeMillis();
		if (failureCount >= failureThreshold) {
			state = CircuitState.OPEN;
		}
	}
	private void reset() {
		failureCount = 0;
		state = CircuitState.CLOSED;
	}
	public CircuitState getState() {
		return state;
	}
}
