public class Car implements Drivable {

    private int currentSpeed;
    private String driverName;

    public Car(String driverName) {
        this.driverName = driverName;
        this.currentSpeed = 0;
    }

    @Override
    public void accelerate(int speedIncrease) {
        currentSpeed += speedIncrease;
        System.out.println(driverName + " accelerates by " + speedIncrease + " km/h. Speed now: " + currentSpeed);
    }

    @Override
    public void brake() {
        if (currentSpeed > 0) {
            currentSpeed -= 10;
            if (currentSpeed < 0) currentSpeed = 0;
        }
        System.out.println(driverName + " applies brakes. Speed now: " + currentSpeed);
    }

    @Override
    public void turnLeft() {
        System.out.println(driverName + " turns the car left.");
    }

    @Override
    public void turnRight() {
        System.out.println(driverName + " turns the car right.");
    }

    public static void main(String[] args) {
        System.out.println("=== Interface Demo ===");
        Car myCar = new Car("Alice");

        myCar.accelerate(30);
        myCar.turnRight();
        myCar.accelerate(20);
        myCar.turnLeft();
        myCar.brake();
        myCar.brake();
        myCar.brake();
    }
}
