package ch5;

public class Dodecaphobia3 {
    public static void main(String[] args) {
        int number = 0; // Start at 0 to account for the first increment before printing
        while (number < 20) { // < instead of <= to avoid printing 22
            number += 2;
            if (number == 12) {
                continue;
            }
            System.out.print(number + " ");
        }
        System.out.println();
    }
}

// Run it and see that 12 is skipped in the output
// 2 4 6 8 10 14 16 18 20

// This program demonstrates the use of the continue statement
// The continue statement basically skips an iteration of a loop but also adds another iteration even when the condition evaluates to false