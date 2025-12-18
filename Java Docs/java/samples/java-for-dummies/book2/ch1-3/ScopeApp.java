public class ScopeApp {
    static int x; // Class variable, accessible in all methods of the class
    public static void main(String[] args) {
        x = 5;
        System.out.println("main x = " + x);
        myMethod();
    }
    public static void myMethod() {
        int y; // Local variable, accessible only within this method 
        y = 10;
        if (y == x + 5) { // This if statement controls the scope of the variable z
            int z;
            z = 15;
            System.out.println("myMethod: z = " + z);
        } // End of scope for z
        System.out.println("myMethod: x = " + x);
        System.out.println("myMethod: y = " + y);
    } // End of myMethod body and therefore the end of scope for y
}

// Scope of variables in Java is determined by the block in which they are declared.
// In simple terms, a variable is accessible only within the block in which it is declared and any nested blocks.
// This is the reason why class variables are accessible in all methods of the class, but local variables are only accessible within the method they are declared in.

// The output of the program will be:
// main x = 5
// myMethod: z = 15
// myMethod: x = 5
// myMethod: y = 10

// Shadowed variables are variables that have the same name as another variable in a different scope.
// ShadowApp.java demonstrates this concept by declaring a variable with the same name in a nested block.