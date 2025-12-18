import java.util.Scanner; // Import the Scanner class from the java.util package
public class MarblesApp {
    static Scanner sc = new Scanner(System.in); // Create a Scanner object to read input from the console
    public static void main(String[] args) {
        int numberOfMarbles; // Declare a variable to store the number of marbles
        int numberOfChildren; // Declare a variable to store the number of children
        int marblesPerChild; // Declare a variable to store the number of marbles each child will receive
        int marblesLeftOver; // Declare a variable to store the number of marbles left over

        System.out.println("Welcome to the marble divvy-upper.");
        System.out.print("Number of marbles: "); // Prompt the user to enter the number of marbles
        numberOfMarbles = sc.nextInt(); // Read the number of marbles from the console
        System.out.print("Number of children: "); // Prompt the user to enter the number of children
        numberOfChildren = sc.nextInt(); // Read the number of children from the console

        marblesPerChild = numberOfMarbles / numberOfChildren; // Calculate the number of marbles each child will receive
        marblesLeftOver = numberOfMarbles % numberOfChildren; // Calculate the number of marbles left over

        System.out.println("Give each child " + marblesPerChild + " marbles."); // Print the number of marbles each child will receive
        System.out.println("You will have " + marblesLeftOver + " marbles left over."); // Print the number of marbles left over
    }
}

// Here's a sample output of the program:
// Welcome to the marble divvy-upper.
// Number of marbles: 93
// Number of children: 5
// Give each child 18 marbles.
// You will have 3 marbles left over.

// You can combine operators to form complicated expressions. When you do, the order of precedence is important. The order of precedence is as follows:
// 1. Increment and decrement operators (++, --)
// 2. Sign operators (+, -)
// 3. Multiplication, division, and modulus (*, /, %)
// 4. Addition and subtraction (+, -)

