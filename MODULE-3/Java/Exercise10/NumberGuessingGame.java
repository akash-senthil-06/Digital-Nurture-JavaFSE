import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        // random number between 1 and 50
        int secretNumber = rand.nextInt(50) + 1;
        int maxAttempts = 7;
        int attemptCount = 0;
        boolean guessedCorrectly = false;

        System.out.println("===== Number Guessing Game =====");
        System.out.println("I picked a number between 1 and 50.");
        System.out.println("You have " + maxAttempts + " tries to guess it.");
        System.out.println("=================================");

        while (attemptCount < maxAttempts && !guessedCorrectly) {
            System.out.print("Attempt " + (attemptCount + 1) + " - Your guess: ");
            int userGuess = sc.nextInt();
            attemptCount++;

            if (userGuess == secretNumber) {
                guessedCorrectly = true;
                System.out.println("Bingo! You got it in " + attemptCount + " tries.");
            } else if (userGuess < secretNumber) {
                System.out.println("Too low. Try a bigger number.");
            } else {
                System.out.println("Too high. Try a smaller number.");
            }
        }

        if (!guessedCorrectly) {
            System.out.println("Out of tries! The number was: " + secretNumber);
        }

        sc.close();
    }
}
