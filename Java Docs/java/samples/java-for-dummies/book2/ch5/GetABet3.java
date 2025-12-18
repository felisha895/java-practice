package ch5;

import java.util.Scanner;

public class GetABet3 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int bank = 1000; // Assume the user has $1,000
        int bet; // The bet entered by the user
        boolean validBet; // Flag to indicate if the bet is valid

        System.out.println("You have $" + bank + " in your bank.");
        do {
            System.out.print("Enter your bet: ");
            bet = sc.nextInt();
            validBet = true;
            if ((bet <= 0) || (bet > bank)) {
                validBet = false;
                System.out.println("Invalid bet. Please enter a bet between 1 and " + bank + ".");
            }
        } while (!validBet);
        System.out.println("Your money's good here.");
    }
}

// In this version, we use a boolean value to check if the bet is valid.
// Outside the loop, the boolean variable validBet is initialized without a value.
// Inside the loop, after the user inputs their bet, validBet is set to true.
// The condition of the do-while loop checks if validBet is false.
// An if statement then checks if the bet is less than or equal to 0 or greater than the bank amount.
// If either condition is true, validBet is set to false, and an error message is displayed.
// The loop continues to iterate until the if's condition is false, meaning a valid bet has been entered.