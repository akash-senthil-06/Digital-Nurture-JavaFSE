import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a word or number: ");
        String inputText = sc.nextLine();

        // remove any spaces and convert to lowercase for fair comparison
        String cleanInput = inputText.replaceAll("\\s+", "").toLowerCase();

        String reversedText = "";
        for (int i = cleanInput.length() - 1; i >= 0; i--) {
            reversedText += cleanInput.charAt(i);
        }

        if (cleanInput.equals(reversedText)) {
            System.out.println("'" + inputText + "' is a palindrome!");
        } else {
            System.out.println("'" + inputText + "' is NOT a palindrome.");
        }

        sc.close();
    }
}
