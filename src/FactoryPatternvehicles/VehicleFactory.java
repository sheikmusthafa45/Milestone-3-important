package FactoryPatternvehicles;

//Factory class
class VehicleFactory {
	public static Vehicle createVehicle(String type) {
		switch (type.toLowerCase()) {
		case "car":
			return new Car();
		case "motorcycle":
			return new Motorcycle();
		default:
			throw new IllegalArgumentException("Unknown vehicle type");
		}
	}
}