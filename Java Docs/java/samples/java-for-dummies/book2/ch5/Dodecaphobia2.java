package ch5;

public class Dodecaphobia2 {
    public static void main(String[] args) {
        int number = 2;
        while (true) {
            if  (number == 12) {
                break;
            }
            System.out.println(number + " ");
            number += 2;
        }
        System.out.println();
    }
}

// Here, the loop looks like an infinite loop because the condition is always true.
// However, the break statement inside the loop will terminate the loop when number reaches 12.