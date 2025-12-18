package ch5;

public class EvenCounter {
    public static void main(String[] args) {
        int number = 2;
        while (number <= 20) {
            System.out.println(number + " ");
            number += 2;
        }
        System.out.println();
    }
}

// Thus the output:
// 2 4 6 8 10 12 14 16 18 20

// First, the condition number <= 20 is evaluated. The loop executed as long as number is less than or equal to 20.
// Number is initialized to 2, so when the loop executes, the number will be 4.
// After printing the number, the statement number += 2 increments number by 2.
// The loop iterates until it gets to 20, at which point the loop will terminate.