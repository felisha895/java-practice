import java.util.Scanner;

public class NestedIfStatement {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter a sales class between 1 and 2: ");
        int salesClass = sc.nextInt();

        if (salesClass == 1) {
            System.out.print("Enter sales amount: ");
            double salesAmount = sc.nextDouble();

            if (salesAmount >= 1000) {
                System.out.println("You get a 10% bonus.");
            } else {
                System.out.println("You get a 5% bonus.");
            }
        } else {
            System.out.print("Enter sales amount: ");
            double salesAmount = sc.nextDouble();

            if (salesAmount >= 1000) {
                System.out.println("You get a 15% bonus.");
            } else {
                System.out.println("You get a 7.5% bonus.");
            }
        }
    }
}

// First, the program checks the sales class if it's 1 or 2.
// If it's one, then the first if is executed and checks if the sales amount is greater than or equal to 1000.
// If true, it prints a message indicating a 10% bonus; otherwise, it prints a 5% bonus.
// If the sales class is not 1, it goes to the else block, which assumes the sales class is 2.
// It then checks the sales amount again for class 2.
// If true, it prints a message indicating a 15% bonus; otherwise, it prints a 7.5% bonus.