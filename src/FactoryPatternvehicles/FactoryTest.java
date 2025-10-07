package FactoryPatternvehicles;

//Test class
class FactoryTest {
public static void main(String[] args) {
Vehicle car = VehicleFactory.createVehicle("car");
Vehicle motorcycle = VehicleFactory.createVehicle("motorcycle");
car.start(); // Prints "Car starting"
motorcycle.start(); // Prints "Motorcycle starting"
}
}
