package OBSERVERPATTERNweathermonitoring;

import java.util.ArrayList;

import java.util.List;

//Subject class
class WeatherStation {
	private List<WeatherObserver> observers;
	private double temperature;
	private double humidity;
	private double pressure;
	public  WeatherStation() {
		observers = new ArrayList<>();
	}
	public void registerObserver(WeatherObserver observer) {
		observers.add(observer);
	}
	public void removeObserver(WeatherObserver observer) {
		observers.remove(observer);
	}
	public void setMeasurements(double temperature, double humidity, double pressure) {
		this.temperature = temperature;
		this.humidity = humidity;
		this.pressure = pressure;
		notifyObservers();
	}
	private void notifyObservers() {
		for (WeatherObserver observer : observers) {
			observer.update(temperature, humidity, pressure);
		}
	}
}
