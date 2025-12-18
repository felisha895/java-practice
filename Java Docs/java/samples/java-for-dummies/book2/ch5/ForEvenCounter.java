package ch5;

public class ForEvenCounter {
    public static void main(String[] args) {
        for (int number = 2; number <= 20; number += 2) {
            System.out.println(number + " ");
        }
        System.out.println();
    }
}

// In this version of the even counter, the first condition initializes variable number to 2.
// The second condition ensures the loop will iterate until the number reaches 20.
// Then, the third condition will increment the number by 2.

// Putting these within a for loop will reduce the size of the code branch drastically, so you can code more simply.