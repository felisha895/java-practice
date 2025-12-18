package ch5;

public class Dodecaphobia {
    public static void main(String[] args) {
        int number = 2;
        while (number <= 20) {
            if  (number == 12) {
                break;
            }
            System.out.println(number + " ");
            number += 2;
        }
        System.out.println();
    }
}

// Number starts at 2 and increments by 2 each iteration
// Loop continues as long as number is less than or equal to 20
// The loop continues to iterate until the number reaches 12, at which a break statement will terminate the loop right away

// Thus the output:
// 2 4 6 8 10