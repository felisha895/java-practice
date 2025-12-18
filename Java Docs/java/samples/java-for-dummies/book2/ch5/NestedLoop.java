package ch5;

public class NestedLoop {
    public static void main(String[] args) {
        for (int x = 1; x < 10; x++) {
            for (int y = 1; y < 10; y++) {
                System.out.print(x + "-" + "y" + " ") ;
            }
            System.out.println();
        }
    }
}

// Nested loops are loops within another loop.
// The inner loop will complete all its iterations before the outer loop continues to its next iteration.