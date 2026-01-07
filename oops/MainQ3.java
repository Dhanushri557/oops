class Car extends Vehicle {
    void openTrunk() {
        System.out.println("Car trunk opened");
    }
}
class Bike extends Vehicle {
    void kickStart() {
        System.out.println("Bike kick started");
    }
}
public class MainQ3{
    public static void main(String[] args) {
        // Create Car object
        Car car = new Car();
        car.start();        // Inherited method
        car.openTrunk();    // Own method
        car.stop();         // Inherited method

        System.out.println("----------------");

        // Create Bike object
        Bike bike = new Bike();
        bike.start();       // Inherited method
        bike.kickStart();   // Own method
        bike.stop();        // Inherited method
    }
}
