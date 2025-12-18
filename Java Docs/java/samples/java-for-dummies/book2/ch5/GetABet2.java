package ch5;

import java.util.Scanner;

public class GetABet2 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int bank = 1000; // Assume the user has $1,000
        int bet; // The bet entered by the user

        System.out.println("You have $" + bank + " in your bank.");
        do {
            System.out.print("Enter your bet: ");
            bet = sc.nextInt();
            if ((bet <= 0) || (bet > bank)) {
                System.out.println("Invalid bet. Please enter a bet between 1 and " + bank + ".");
            }
        } while ((bet <= 0) || (bet > bank));
        System.out.println("Your money's good here.");
    }
}

// In this version, we use the same thing as the previous version except it generates an error message
// When the user's input is equal to 0 or bet is greater than the bank's value, it generates an error message and the loop will iterate
// The loop will continue to iterate until the user enters valid input