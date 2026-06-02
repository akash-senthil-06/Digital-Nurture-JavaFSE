import java.util.Scanner;

public class LeapYearChecker {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a year (e.g. 2024): ");
        int yearValue = scan.nextInt();

        // leap year logic: divisible by 4, but not by 100 unless also by 400
        boolean isLeap = false;
        if (yearValue % 4 == 0) {
            if (yearValue % 100 == 0) {
                if (yearValue % 400 == 0) {
                    isLeap = true;
                }
            } else {
                isLeap = true;
            }
        }

        if (isLeap) {
            System.out.println(yearValue + " is a leap year.");
        } else {
            System.out.println(yearValue + " is not a leap year.");
        }

        scan.close();
    }
}
