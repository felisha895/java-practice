package ch5;

public class EvenCounter2 {
    public static void main(String[] args) {
        int number = 2;
        do {
            System.out.println(number + " ");
            number += 2;
        } while (number <= 20);
        System.out.println();
    }
}

// This follows a do-while loop structure.
// The loop will iterate once and check to see if the condition is true before continuing to iterate.
// It is also called a post-test loop.