import java.util.Scanner;

public class StringReversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string to reverse: ");
        String original = sc.nextLine();

        // approach 1: using a loop
        String reversedByLoop = "";
        for (int i = original.length() - 1; i >= 0; i--) {
            reversedByLoop += original.charAt(i);
        }
        System.out.println("Reversed (loop method): " + reversedByLoop);

        // approach 2: using StringBuilder
        StringBuilder sb = new StringBuilder(original);
        String reversedByBuilder = sb.reverse().toString();
        System.out.println("Reversed (StringBuilder): " + reversedByBuilder);

        // check if both approaches match
        boolean match = reversedByLoop.equals(reversedByBuilder);
        System.out.println("Both methods agree: " + match);

        sc.close();
    }
}
