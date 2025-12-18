package ch5;

public class CountForever {
    public static void main(String[] args) {
        int number = 2;
        while (true) {
            System.out.println(number + " ");
            number += 2;
        }
    }
}

// The while loop is intentionally set to true, so the loop will never terminate
// As a result, this will be an infinite loop until the console is manually stopped or the computer shuts off