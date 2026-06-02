public class Vehicle {

    protected String manufacturer;
    protected int maxSpeed;
    protected String fuelType;

    public Vehicle(String manufacturer, int maxSpeed, String fuelType) {
        this.manufacturer = manufacturer;
        this.maxSpeed = maxSpeed;
        this.fuelType = fuelType;
    }

    public void startEngine() {
        System.out.println("Vehicle engine is starting...");
    }

    public void showSpecs() {
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Max Speed: " + maxSpeed + " km/h");
        System.out.println("Fuel Type: " + fuelType);
    }
}
