public class Car extends Vehicle {

    private int numberOfDoors;
    private boolean hasSunroof;

    public Car(String manufacturer, int maxSpeed, String fuelType, int numberOfDoors, boolean hasSunroof) {
        super(manufacturer, maxSpeed, fuelType);
        this.numberOfDoors = numberOfDoors;
        this.hasSunroof = hasSunroof;
    }

    @Override
    public void startEngine() {
        System.out.println("Car engine roars to life! Vroom vroom!");
    }

    public void honkHorn() {
        System.out.println("Beep beep!");
    }

    @Override
    public void showSpecs() {
        super.showSpecs();
        System.out.println("Doors: " + numberOfDoors);
        System.out.println("Sunroof: " + (hasSunroof ? "Yes" : "No"));
    }

    public static void main(String[] args) {
        System.out.println("=== Inheritance Demo ===");
        Vehicle genericVehicle = new Vehicle("Generic", 120, "Petrol");
        genericVehicle.startEngine();
        genericVehicle.showSpecs();

        System.out.println("\n--- Now the Car subclass ---");
        Car mySedan = new Car("Honda", 200, "Diesel", 4, true);
        mySedan.startEngine();
        mySedan.honkHorn();
        mySedan.showSpecs();
    }
}
