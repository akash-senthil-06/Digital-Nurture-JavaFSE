import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Which number's table do you want? ");
        int tableNum = input.nextInt();

        System.out.println("Multiplication Table for " + tableNum + ":");
        // loop from 1 to 10 to print the table
        for (int i = 1; i <= 10; i++) {
            int product = tableNum * i;
            System.out.println(tableNum + " x " + i + " = " + product);
        }

        input.close();
    }
}
