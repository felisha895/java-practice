import java.util.Scanner;
public class ScannerApp {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter an integer:");
        int x = sc.nextInt(); // Read an integer from the console
        System.out.println("You entered: " + x + ".");
    }
}

// ScannerApp.java demonstrates the use of the Scanner class to read input from the user in Java. The Scanner class is part of the java.util package and provides methods for parsing primitive types and strings using regular expressions. It is commonly used to read input from various sources, including keyboard input, files, and network connections. The Scanner class is a simple and convenient way to read user input in Java programs. It can be used to read different types of data, such as integers, floating-point numbers, strings, and more. The Scanner class also provides methods for checking if there is more input available and for skipping over unwanted input. Overall, the Scanner class is a powerful tool for handling user input in Java programs.

// Before using the Scanner class, you need to import it from the java.util package. You can do this by adding the following line at the beginning of your Java program:
// import java.util.Scanner;

// Note that java and util are not capitalized, but Scanner is.

// If you're using other classes from the java.util package, you can import them in the same way. For example, if you want to use the entire java.util package, you can use the following import statement:
// import java.util.*;

// Before using the Scanner class to read input from the console, you need to create an instance of the Scanner class. You can do this by using the following code:
// Scanner sc = new Scanner(System.in);

// This creates a new Scanner object named sc that reads input from the standard input stream (System.in), which is typically the keyboard.

// Here are all of the scanner class methods that are used to read input from the console:
// 1. nextInt(): Reads an integer value from the console.
// 2. nextDouble(): Reads a double value from the console.
// 3. nextFloat(): Reads a float value from the console.
// 4. nextLong(): Reads a long value from the console.
// 5. nextShort(): Reads a short value from the console.
// 6. nextByte(): Reads a byte value from the console.
// 7. nextBoolean(): Reads a boolean value from the console (true or false).
// 8. next(): Reads a single word (token) from the console.
// 9. nextLine(): Reads an entire line of text from the console, including spaces.  

// For example, the nextInt() method reads an integer value from the console, while the nextLine() method reads an entire line of text. The next() method reads a single word (token) from the console, which is useful for reading strings without spaces.

// When nextInt() is called, the program waits for the user to enter an integer value. Once the user enters a value and presses Enter, the program continues executing. If the user enters a non-integer value, a java.util.InputMismatchException will be thrown, indicating that the input is not of the expected type. To handle this exception, you can use a try-catch block to catch the exception and prompt the user to enter a valid integer value.

// If the user enters a value that is not an integer, the program crashes. As this happens, it displays the following error message:
// Exception in thread "main" java.util.InputMismatchException: For input string: "abc"
// 	at java.base/java.util.Scanner.nextInt(Scanner.java:2237)
// 	at java.base/java.util.Scanner.nextInt(Scanner.java:2198)
// 	at ScannerApp.main(ScannerApp.java:7)

// You can prevent nextInt and similar methods from crashing the program by using the following methods to test the next input to see if it is valid before reading it:
// 1. hasNextInt(): Returns true if the next token in the input is an integer value.
// 2. hasNextDouble(): Returns true if the next token in the input is a double value.
// 3. hasNextFloat(): Returns true if the next token in the input is a float value.
// 4. hasNextLong(): Returns true if the next token in the input is a long value.
// 5. hasNextShort(): Returns true if the next token in the input is a short value.
// 6. hasNextByte(): Returns true if the next token in the input is a byte value.
// 7. hasNextBoolean(): Returns true if the next token in the input is a boolean value (true or false).

// If you prefer to get user input from a GUI instead of the console, you can use the JOptionPane class from the javax.swing package. The JOptionPane class provides methods for displaying dialog boxes and getting user input in a graphical user interface (GUI). It is commonly used in Java Swing applications to create simple dialog boxes for user interaction.

// The DialogApp.java program demonstrates how to use the JOptionPane class to get user input in a GUI. The program creates a dialog box that prompts the user to enter an integer and then displays the corresponding integer with the entered value.