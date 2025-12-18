// Use foreach to loop through an array of 20 integers and print each one to the console

import java.util.Arrays;

public class LoopThroughArray {
    public static void main(String[] args) {
        int[] numbers = {
            5, 12, 7, 3, 9, 15, 22, 8, 14, 6,
            11, 19, 4, 10, 18, 2, 20, 1, 17, 13
        };

        System.out.println(Arrays.toString(numbers));

        for (int number : numbers) {
            System.out.println(number);
        }
    }
}
