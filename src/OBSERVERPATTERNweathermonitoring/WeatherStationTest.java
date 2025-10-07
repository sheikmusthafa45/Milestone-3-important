package OBSERVERPATTERNweathermonitoring;

//Test class
class WeatherStationTest {
	public static void main(String[] args) {
		WeatherStation weatherStation = new WeatherStation();

		WeatherDisplay display1 = new WeatherDisplay("Display 1");
		WeatherDisplay display2 = new WeatherDisplay("Display 2");

		weatherStation.registerObserver(display1);
		weatherStation.registerObserver(display2);

		weatherStation.setMeasurements(25.2, 65.0, 1013.1);
	}
}

