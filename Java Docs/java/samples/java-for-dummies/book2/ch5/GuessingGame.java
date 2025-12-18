package ch5;

import java.util.Scanner;

// This uses all the pillars from Chapter 5 to create a full-on guessing game program.

public class GuessingGame {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        boolean keepPlaying = true;
        System.out.println("Let's play a guessing game!");
        while (keepPlaying) {
            boolean validInput;
            int number, guess;
            String answer;

            number = (int) (Math.random() * 10) + 1; // Random number between 1 and 10

            // Get the guess
            System.out.println("\nI'm thinking of a number " + "between 1 and 10.");
            System.out.println("What do you think it is?");
            do {
                guess = sc.nextInt();
                validInput = true;
                if ((guess < 1) || (guess > 10)) {
                    System.out.print("I said, between 1 and 10. Try again: ");
                    validInput = false;
                }
            } while (!validInput);

            // Check the guess
            if (guess == number) {
                System.out.println("You're right!");
            } else {
                System.out.println("You're wrong! " + "The number was " + number);
            }

            // Play again?
            do {
                System.out.print("\nPlay again? (Y or N)");
                answer = sc.next();
                validInput = true;
                if (answer.equalsIgnoreCase("Y"));
                else if (answer.equalsIgnoreCase("N")) {
                    keepPlaying = false;
                } else {
                    validInput = false;
                }
            } while (!validInput);
        }
        System.out.println("\nThanks for playing!");
    }
}

// Line 10 defines a boolean variable keepPlaying that is initialized to true, and will change to false when the user wants to stop playing.
// Lines 12-50 is the main while loop and will continue as long as keepPlaying is true.
// Line 13 defines a boolean variable validInput to be used for input validation later in the program.
// Line 17 picks out a random number between 1 and 10 using Math.random().
// Lines 22-29 is a do-while loop that gets the user's guess and checks to see if it's valid input (between 1 and 10).
// Lines 32-37 checks to see if the user's guess matches the random number and displays the appropriate message.
// Lines 40-49 is another do-while loop that asks the user if they want to play again and checks for valid input (Y or N).
// If the user enters N, keepPlaying is set to false, which will end the main while loop.