import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double numA = keyboard.nextDouble();

        System.out.print("Enter second number: ");
        double numB = keyboard.nextDouble();

        // performing basic arithmetic
        double sumVal = numA + numB;
        double diffVal = numA - numB;
        double prodVal = numA * numB;
        double quotVal = 0.0;
        if (numB != 0) {
            quotVal = numA / numB;
        }

        System.out.println("Addition result: " + sumVal);
        System.out.println("Subtraction result: " + diffVal);
        System.out.println("Multiplication result: " + prodVal);
        if (numB != 0) {
            System.out.println("Division result: " + quotVal);
        } else {
            System.out.println("Cannot divide by zero!");
        }

        keyboard.close();
    }
