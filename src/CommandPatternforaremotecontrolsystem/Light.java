package CommandPatternforaremotecontrolsystem;

class Light {
	private String location;
	public Light(String location) {
		this.location = location;
	}
	public void turnOn() {
		System.out.println(location + " light is on");
	}

	public void turnOff() {
		System.out.println(location + " light is off");
	}
}