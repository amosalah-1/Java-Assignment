import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int secret = (int) (Math.random() * 50) + 1;

        int guess;
        int attempts = 0;

        System.out.println("Guess a number from 1 to 50");

        do {
            System.out.print("Enter your guess: ");
            guess = input.nextInt();

            attempts++;

            if (guess > secret) {
                System.out.println("Too high");
            } else if (guess < secret) {
                System.out.println("Too low");
            } else {
                System.out.println("Correct!");
            }

        } while (guess != secret);

        System.out.println("Attempts = " + attempts);

        input.close();
    }
}
