import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int playAgain = 1;

        while (playAgain == 1) {
            int number = rand.nextInt(100) + 1;
            int guess = 0;
            int attempts = 0;
            int maxAttempts = 5;

            System.out.println("Guess a number between 1 and 100");

            while (guess != number && attempts < maxAttempts) {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess > number) {
                    System.out.println("Too high!");
                } else if (guess < number) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Correct! You guessed it in " + attempts + " attempts");
                }
            }

            if (guess != number) {
                System.out.println("Out of attempts! Number was: " + number);
            }

            System.out.print("Play again? (1 = Yes, 0 = No): ");
            playAgain = sc.nextInt();
        }

        sc.close();
    }
}
