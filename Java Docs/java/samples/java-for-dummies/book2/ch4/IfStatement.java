import java.util.Scanner;

public class IfStatement {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter commission rate: ");
        double commissionRate = sc.nextDouble();

        if (commissionRate < 0.1) {
            System.out.println("Low commission rate");
        }
    }
}

// Here, we're getting the commission rate from the user and checking to see if it's below 0.1.
// If it is, we print a message indicating that the commission rate is low.
// If it's false, then nothing will be printed.

/*
    Syntax:
    if (condition) {
        // code to be executed if condition is true
    }
*/