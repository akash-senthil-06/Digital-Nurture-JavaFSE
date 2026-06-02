import java.util.Scanner;

public class EvenOddChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a whole number: ");
        int userNum = sc.nextInt();

        // check if the number is even using modulo operator
        if (userNum % 2 == 0) {
            System.out.println(userNum + " is an even number.");
        } else {
            System.out.println(userNum + " is an odd number.");
        }

        sc.close();
    }
}
