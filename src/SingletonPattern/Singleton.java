package SingletonPattern;

public class Singleton {
	private static volatile Singleton instance;
	private String data;
	private Singleton() {
		// Private constructor to prevent instantiation
	}
	public static Singleton getInstance() {
		if (instance == null) {
			synchronized (Singleton.class) {
				if (instance == null) {
					instance = new Singleton();
				}
			}
		}
		return instance;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
}

