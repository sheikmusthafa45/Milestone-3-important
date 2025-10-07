package OBSERVERPATTERNweathermonitoring;

//Concrete observer
class WeatherDisplay implements WeatherObserver {
	private String name;
	public WeatherDisplay(String name) {
		this.name = name;
	}
	@Override
	public void update(double temperature, double humidity, double pressure) {
		System.out.println(name + " - Temperature: " + temperature + 
				"°C, Humidity: " + humidity + 
				"%, Pressure: " + pressure + " hPa");
	}
}
