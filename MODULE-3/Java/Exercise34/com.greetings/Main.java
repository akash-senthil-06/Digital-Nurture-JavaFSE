package com.greetings;

// import the utility class from the other module
import com.utils.Utility;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Greetings Module ===");

        // use the Utility class from com.utils module
        String message = "Hello from modular Java!";
        String formatted = Utility.formatMessage(message);
        System.out.println("Formatted: " + formatted);

        int total = Utility.addNumbers(15, 27);
        System.out.println("Sum: " + total);

        boolean isEven = Utility.isEvenNumber(42);
        System.out.println("Is 42 even? " + isEven);

        System.out.println("=== Done ===");
    }
}
