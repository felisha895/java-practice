public class IfElseStatement {
    public static void main(String[] args) {
        int x = 9;
        int y = 10;

        int total = x + y;

        if (total == 21) {
            System.out.println("9 + 10 equals 21.");
        } else {
            System.out.println("9 + 10 equals " + total + ", not 21.");
        }
    }
}

// We are adding x and y to get the total. The condition checks of the total is equal to 21.
// If it is, it prints a message confirming that 9 + 10 equals 21.
// If the condition is false, it goes to the else block and prints the actual total.