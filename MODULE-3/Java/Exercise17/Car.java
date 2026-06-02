public class Car {

    // instance variables
    private String brand;
    private String model;
    private int year;
    private double price;

    // parameterized constructor
    public Car(String brand, String model, int year, double price) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
    }

    // getter methods
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }

    // setter method for price (maybe price changes over time)
    public void setPrice(double newPrice) {
        this.price = newPrice;
    }

    // display car details
    public void displayInfo() {
        System.out.println("Car: " + year + " " + brand + " " + model);
        System.out.println("Price: $" + price);
    }

    public static void main(String[] args) {
        // creating a Car object
        Car myRide = new Car("Toyota", "Camry", 2023, 28500.00);
        myRide.displayInfo();

        System.out.println("\n--- Accessing via getters ---");
        System.out.println("Brand: " + myRide.getBrand());
        System.out.println("Model: " + myRide.getModel());

        // updating price
        myRide.setPrice(27500.00);
        System.out.println("Updated price: $" + myRide.getPrice());
    }
}
