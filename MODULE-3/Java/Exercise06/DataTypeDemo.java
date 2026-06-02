public class DataTypeDemo {
    public static void main(String[] args) {
        // showing off the primitive data types in Java
        int age = 25;
        double priceTag = 199.99;
        char gradeLetter = 'A';
        boolean isActive = true;

        System.out.println("--- Primitive Data Types Demo ---");
        System.out.println("Integer (int): " + age);
        System.out.println("Double (double): " + priceTag);
        System.out.println("Character (char): " + gradeLetter);
        System.out.println("Boolean (boolean): " + isActive);

        System.out.println("\n--- Some mini operations ---");
        int newAge = age + 10;
        double discountedPrice = priceTag * 0.85;
        System.out.println("Age after 10 years: " + newAge);
        System.out.println("Price after 15% discount: " + discountedPrice);
    }
}
