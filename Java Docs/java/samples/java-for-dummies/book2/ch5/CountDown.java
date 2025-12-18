package ch5;

public class CountDown {
    public static void main (String[] args) {
        for (int count = 10; count > 1; count--) {
            System.out.println(count);
        }
    }
}

// This time, we are counting down from 10.
// The second condition ensures the loop will continue iterating as long as variable count is greater than or equal to 1.
// The third condition will decrement the count by 1.