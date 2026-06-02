import java.util.Scanner;

public class FactorialCalculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int inputNum = scan.nextInt();

        if (inputNum < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long factorialResult = 1;
            // iterative multiplication from 1 up to the number
            for (int i = 1; i <= inputNum; i++) {
                factorialResult *= i;
            }
            System.out.println(inputNum + "! = " + factorialResult);
        }

        scan.close();
    }
}
