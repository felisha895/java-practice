import javax.swing.JOptionPane; // Import the JOptionPane class from the javax.swing package
public class DialogApp {
    public static void main(String[] args) {
        String s;
        s = JOptionPane.showInputDialog("Enter an integer:"); // Display a dialog box to prompt the user for input
        int x = Integer.parseInt(s); // Convert the input string to an integer using Integer.parseInt()
        System.out.println("You entered: " + x + "."); // Print the entered integer to the console
    }
}

// Note: The incorrect input handling in the DialogApp.java program is similar to the ScannerApp.java program. If the user enters a non-integer value, a NumberFormatException will be thrown, indicating that the input cannot be parsed as an integer. To handle this exception, you can use a try-catch block to catch the exception and prompt the user to enter a valid integer value.

// To create your own data types, you can use enumerations (enums) and classes. Enums are a special type of class that represents a fixed set of constants, while classes are used to define objects with properties and methods. You can create your own data types by defining enums and classes in your Java programs. This allows you to create more complex data structures and encapsulate related data and behavior within a single entity.

// public enum CardSuit {
//     HEARTS, DIAMONDS, CLUBS, SPADES; // Enum constants representing the four suits of a standard deck of playing cards
// }

// You can declare variables of the enum type like this:
// CardSuit suit;

// Then, you can assign a value to the variable like this:
// suit = CardSuit.HEARTS; // Assigning the HEARTS constant to the suit variable

// The EnumTest.java program demonstrates how to use enums in Java. The program defines an enum called CardSuit, which represents the four suits of a standard deck of playing cards. It then declares a variable of the CardSuit type and assigns it a value from the enum. Finally, it prints the value of the variable to the console.