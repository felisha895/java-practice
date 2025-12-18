public class ShadowApp {
    static int x; // Class variable, accessible in all methods of the class
    public static void main(String[] args) {
        x = 5; // Assigning value to class variable x
        System.out.println("x = " + x);
        int x; // Local variable x, shadows the class variable x
        x = 10; // Assigning value to local variable x
        System.out.println("x = " + x); // This will print the local variable x
        System.out.println("ShadowApp.x = " + ShadowApp.x); // This will print the class variable x
    } // End of main method, class variable x is no longer shadowed
} // End of ShadowApp class, class variable x falls out of scope

// Thus, the output:
// x = 5
// x = 10
// ShadowApp.x = 5

// Note: The scope of the local variable x begins when it is declared, and the shadowing also begins at that point.
// As a result, if you try to access the variable between the declaration and the assignment, it will give a compilation error because the local variable x is not initialized yet.

// Therefore, it is suggested to avoid using the same name for class variables and local variables to prevent confusion and potential errors in your code.

// System.out.println is commonly used to display output on the console in Java

// Java programs are design to work in a terminal input/output environment, where the user can enter input and the program can display output on the console.
// Every Java program has three I/O streams: standard input (System.in), standard output (System.out), and standard error (System.err).

// Standard input is used to read data from the keyboard, standard output is used to display data on the console, and standard error is used to display error messages on the console.

// To redirect the standard output to a file, you can use the following command in the terminal:
// java TestApp > output.txt

// This will redirect the output of the program to a file named output.txt instead of displaying it on the console. Any text sent to the standard error stream will still be displayed on the console.
// When you use a single > sign for redirection, it will overwrite the file if it already exists. If you want to append the output to the file instead of overwriting it, you can use the >> operator like this:
// java TestApp >> output.txt

// Then, if the output.txt file already exists, the new output will be added to the end of the file instead of overwriting it. This is useful for keeping a log of outputs from multiple runs of the program.

// Both System.out and System.err are instances of the PrintStream class, which provides methods for printing formatted representations of objects to a text-output stream. The PrintStream class is part of the java.io package, which contains classes for input and output through data streams, serialization, and the file system.
// You can use both methods with either a String or a primitive data type as an argument.

// The difference between print and println is that print does not append a newline character at the end of the output, while println does. This means that if you use print, the next output will be on the same line, while with println, the next output will be on a new line.

// Here is an example of using print and println:
// int i = 64;
// int j = 23;
// System.out.print(i);
// System.out.print(" and ");
// System.out.println(j);

// Thus, the output will be:
// 64 and 23

// Noth that you can do the same thing with a single call to println by using string concatenation:
// int i = 64;
// int j = 23;
// System.out.println(i + " and " + j);