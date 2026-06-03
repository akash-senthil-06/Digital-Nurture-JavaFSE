package Exercise21;

import java.util.Scanner;

public class CustomExceptionDemo {

    // validates age and throws custom exception if out of bounds
    static void checkEligibility(int years) throws InvalidAgeException {
        if (years < 0 || years > 150) {
            throw new InvalidAgeException("Age is outside valid range", years);
        }
        if (years < 18) {
            throw new InvalidAgeException("Person is underage", years);
        }
        System.out.println(">> Age " + years + " is valid for registration.");
    }

    public static void main(String[] args) {
        Scanner inputScan = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int userAge = inputScan.nextInt();

        try {
            // attempt validation
            checkEligibility(userAge);
            System.out.println("Registration successful.");
        } catch (InvalidAgeException ex) {
            // handle our custom exception
            System.err.println("Error: " + ex.getMessage());
            System.err.println("Offending value: " + ex.getOffendingAge());
            System.err.println("Full details: " + ex);
        } finally {
            inputScan.close();
            System.out.println("-- Validation attempt finished --");
        }
    }
}
