public class MethodOverloading {

    // overloaded methods - same name, different parameters
    public static int computeArea(int side) {
        return side * side;   // square area
    }

    public static int computeArea(int length, int width) {
        return length * width;   // rectangle area
    }

    public static double computeArea(double radius) {
        return Math.PI * radius * radius;   // circle area
    }

    public static void main(String[] args) {
        System.out.println("=== Method Overloading Demo ===");

        int square = computeArea(7);
        System.out.println("Area of square (side=7): " + square);

        int rect = computeArea(5, 8);
        System.out.println("Area of rectangle (5x8): " + rect);

        double circle = computeArea(4.5);
        System.out.println("Area of circle (radius=4.5): " + circle);
    }
}
