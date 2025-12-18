package ch5;

import java.util.Scanner;

public class NumberPhobia {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int number = 2;
        String input;

        while (true) {
            System.out.println(number);
            System.out.print("Do you want to continue? (y/n): ");
            input = sc.next();
            if (input.equalsIgnoreCase("n")) {
                break;
            }
            number += 2;
        }
        System.out.println("\nWhew! That was close. \n");
    }
}

// This program basically lets the user control an infinite loop
// The loop starts with number initialized to 2 and increments by 2 each iteration
// After printing the number, the user is prompted to continue or stop
// If the user inputs 'n' or 'N', the break statement will terminate the loop