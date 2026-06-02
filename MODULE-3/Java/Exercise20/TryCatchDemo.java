import java.util.Scanner;

public class TryCatchDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Example 1: ArithmeticException ---
        System.out.println("--- Division by Zero ---");
        try {
            System.out.print("Enter numerator: ");
            int numerator = sc.nextInt();
            System.out.print("Enter denominator: ");
            int denominator = sc.nextInt();

            int quotient = numerator / denominator;
            System.out.println("Result: " + quotient);
        } catch (ArithmeticException e) {
            System.out.println("Oops! Cannot divide by zero. " + e.getMessage());
        }

        // consume leftover newline
        sc.nextLine();

        // --- Example 2: ArrayIndexOutOfBoundsException ---
        System.out.println("\n--- Array Index Out of Bounds ---");
        int[] sampleArray = {10, 20, 30, 40, 50};

        try {
            System.out.print("Enter an index (0-4) to access: ");
            int index = sc.nextInt();

            int value = sampleArray[index];
            System.out.println("Value at index " + index + " is: " + value);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid index! Please stick to 0 through 4. " + e.getMessage());
        } finally {
            System.out.println("This 'finally' block always runs, exception or not.");
        }

        System.out.println("\nProgram continues after exception handling...");
        sc.close();
    }
}
