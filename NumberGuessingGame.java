package demo;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String choice;
        int game = 1;

        do {
            int number;

            if (game == 1)
                number = 35;
            else
                number = 80;

            int attempts = 0;
            int max = 7;

            System.out.println("Guess a number between 1 and 100");

            while (attempts < max) {

                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                attempts++;

                if (guess == number) {
                    System.out.println("Correct! You guessed it in " 
                                       + attempts + " attempts.");
                    break;
                }
                else if (guess > number) {
                    System.out.println("Too High!");
                }
                else {
                    System.out.println("Too Low!");
                }
            }

            System.out.print("Play Again? (yes/no): ");
            choice = sc.next();

            System.out.println();

            game++;

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Thank you for playing!");

        sc.close();
    }
}
