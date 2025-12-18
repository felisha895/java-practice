package ch5;

import java.util.Scanner;

public class GetABet {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int bank = 1000; // Assume the user has $1,000
        int bet; // The bet entered by the user

        System.out.println("You have $" + bank + " in your bank.");
        do {
            System.out.print("Enter your bet: ");
            bet = sc.nextInt();
        } while ((bet == 0) || (bet > bank));
        System.out.println("Your money's good here.");
    }
}

// This follows something called input validation.
// The loop will iterate at least once to get user input
// The if statement will check to see if the user entered 0 or more than they have in the bank.
// If either condition is true, the loop will continue to iterate until valid input is received.
// That means a number between 1 and the amount in the bank will be accepted.

// Another term for invalid input is "trapping" the user in a loop until they provide valid input.