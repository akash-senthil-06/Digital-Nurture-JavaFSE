import java.util.Scanner;

public class ArraySumAverage {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers do you want to enter? ");
        int size = sc.nextInt();

        int[] numbers = new int[size];

        // reading values into the array
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        // computing sum and average
        int totalSum = 0;
        for (int num : numbers) {
            totalSum += num;
        }

        double avgValue = (double) totalSum / numbers.length;

        System.out.println("\nArray elements:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("  Index " + i + " -> " + numbers[i]);
        }

        System.out.println("Sum of all elements: " + totalSum);
        System.out.println("Average value: " + avgValue);

        sc.close();
    }
}
