package ch5;

public class ForDodecaphobia {
    public static void main(String[] args) {
        for (int number = 2; number <= 20; number += 2) {
            if (number == 12) {
                break;
            }
            System.out.print(number + " ");
        }
        System.out.println();
    }
}

// Back to fearing the number 12, we break out of the for loop by using the same if statement I used from the while loop.