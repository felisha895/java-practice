public class RelationalOperator {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;

        // Using relational operators to compare values
        System.out.println("a < b: " + (a < b));   // true
        System.out.println("a <= b: " + (a <= b)); // true
        System.out.println("a > b: " + (a > b));   // false
        System.out.println("a >= b: " + (a >= b)); // false
        System.out.println("a == b: " + (a == b)); // false
        System.out.println("a != b: " + (a != b)); // true
    }
}

// Relational operators are used to compare two values and return a boolean result (true or false).
// Keep in mind that the == operator checks for equality, while the = operator is used for assignment.
// If we use an if statement with the assignment operator, it will always evaluate to true since the assignment itself is successful.