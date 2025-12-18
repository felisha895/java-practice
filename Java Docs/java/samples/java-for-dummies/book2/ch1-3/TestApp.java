// How can we initialize a variable?

// public class TestApp {
//     public static void main(String[] args) {
//         int i;
//         System.out.println("The value of i is " + i); // it won't compile because the variable is not initialized first
//     }
// }

public class TestApp {
    public static void main(String[] args) {
        int i;
        i = 0;
        int x = 0;
        int x2 = 5, y = 10;
        int s = 2;
        String lastName = "Lowe";
        double radius = 15.4;

        System.out.println("i is " + i); // i is now initialized just before using it
        System.out.println(lastName + " walks from " + x + " inches to " + radius + " inches.");
        System.out.println("From " + x + " to " + x2 + " to " + y);
        System.out.println(s + s + " equals four"); // Java can't differentiate between an operation with integers to strings, so Java will calculate too quickly
        System.out.println("9 plus 10 is " + 10 + y++);
    }
}

// Java also allows us to use initializers to initialize a variable

// public class TestApp {
//     public static void main(String[] args) {
//         int x = 0;
//         String lastName = "Lowe";
//         double radius = 15.4;
//     }
// }

// When you use multiple variables, they can be initialized to their own value; in other words, we can initialize multiple variables at once with the int keyword.
// int x = 5, y = 10;

// static int x, y = 5;

//   ^  Here, you might think here that both x and y would initialize to 5, but the initialization only applies to 5 and the default x is 0. Using static to initialize a variable is not allowed if it is local, so the compiler will spit out an error because x is not properly initialized
// Using static: "TestApp.java:33: error: illegal start of expression
//         static int x, y = 5;
//         ^
// TestApp.java:35: error: class, interface, enum, or record expected
// }
// ^
// 2 errors"

// There is a concept known is finalization, also known as constants. We can finalize a variable by using final. This ensures that the variable cannot be changed one it's initialized

// final int WEEKDAYS = 5;

// This is just a final variable. To make it a constant, add static

// static final int WEEKDAYS = 5;

// We don't require capital letters for this, but programmers use them to easily differentiate between a variable and a constant

// Like Python, Java has limitations on what type of data is mentioned. for example, 3.1415 is a double type and int only tolerates whole numbers, so the compiler will spit out an error like this:

// TestApp.java:57: error: incompatible types: possible lossy conversion from double to int
// x = 3.1415;
// ^
// 1 error

// int is 32 bits, stores from -2000000000 to 2000000000
// long is 64 bits, stores from -9000000000000 to 9000000000000
// In some cases, we don't even need long values. short is 2 bytes, stores -32768 to 32767. byte is only one byte, stores -128 to 127
// But we don't really need to use short and byte for larger applications, so we reccomend using int and long

// Java allows to store data types to initialized variables. For example:

// int xInt;
// long yLong;
// xInt = 32;
// yLong = xInt;

// This is a narrowing conversion because we were going from a larger to an smaller value.

// We can assign the value of xInt to yLong because yLong is larger than xInt. Java does not allow the converse. However:

// int xInt;
// long yLong;
// yLong = 32;
// xInt = yLong;

// This is a widening conversion because we were going from a smaller to a larger value.

// long xLong1 = 58473882;
// long xLong2 = 58_473_882;

// Including underscores in a very large number will make tham easier to read

// With floats, you mention a decimal point. We have float and double as the types. You should always use double if dealing with fractional values

// Floats will only tolerate about 6 decimal places, while doubles tolerate 15
// The actual value of floating point value indicates how many significant digits the value can have following its desimal point float can have 6, which ain't that precise
// double has 15, which is more precise
// In scientific notation, the left value is the base (the mantissa) and the exponent (the right side)
// Scientific notation exponents supports float for -127 to 128 and double -1023 to 1024, which is capable for very small or large numbers

// For floating point literals, we include a decimal point like this:

// double period = 99.0;

// This avoids the confusion of assigning what looks like an integer to a floating point variable

// Assigning a decimal to a numeric literal, Java assumes it floats, but Java can't convert double to floats, so the following will recieve a compiler error:

// TestApp.java:105: error: incompatible types: possible lossy conversion from double to float
//         float period = 99.0;
//                        ^
// 1 error

// Forcing the numeric literal to be a float requires an F at the end of the number like this:

// float period = 99.0F;

// Using a mix of double and float types, you can designate your double literals as such by using D for your number.

// float value1 = 199.33F;
// double value2 = 200495.995D;

// If you omit the suffix, D is assumed. You can actually omit the D suffix for double literals.

// Using scientific notation is noted as 1e10

// The char type only uses one character, not a string. Strings use the String method.

// In a char variable, this is called the character literal, which is enclosed in apostrophes.

// char code = 'X';

// Using double quotes won't compile because quotation marks declare strings. not characters

// TestApp.java:130: error: incompatible types: String cannot be converted to char
//     char code = "X";
//                 ^
// 1 error

// You can also assign a char to an integer value like this:

// char cr = 013;

// Java can handle 32 bit UTF-16 like this one, but only allows 16 bit UTF-16 encoding

// Character constants used for escaping are \b, \t, \n, \f, \r, \", \', and \\

// Booleans are essential in programming as they signify true and false values

// boolean enrolled = true;
// boolean credited = false;

// Here, enrolled variables are declared and initialized to a true value, and credited values are declared and initialized to false values both at type boolean.

// Wrapper classes are longer than privitive class types and their first letter is capitalized

// Reference types are types that are based on classes than primitive types that are built into Java. That's one of the basics of object-oriented programming

// When you create objects from classes, Java allocates memory required for Java to store said object. Then you assign object to variable, it becomes a reference to object

// Imagine a bouncy ball as a program. The class Ball is initialized to determine the behavior of the ball.

// Ball b;

// Here, the variable b is a variable of type Ball.

// Creating new instances of objects require you to use the new keyword. This second reference to the class name is actually responsible for initializing the new object. Such methods are called constructors. The variable with type Ball calls the Ball class constructor to create a new Ball object, and assigns a reference to the Ball object to a variable.

// Ball b = new Ball();

// Ball b1 = new Ball();
// Ball b2 = b1;

// Here, there are two variables: b1 and b2. The Ball object is created and b1 is assigned reference to it. In the second statement, b2 is assigned reference to the same object that is referenced in b1. As a result, both b1 and b2 refer to the same Ball object.

// If you use one of these variables to change aspects, the change is visible to the ball no matter which variable you use. Suppose that the Ball class has a method called setSpeed that lets you set the speed of the ball to any int value and a getSpeed method that returns an integer value that reflects the ball's speed. Here are the statements:

// b1.setSpeed(50);
// b2.setSpeed(100);
// int speed = b1.getSpeed();

// With these statements, is the value of the speed variable 50 or 100? The correct answer is 100. Because b1 and b2 refer to the same Ball object, changing the speed by using b2 affects b1 as well.

// There's a thing called local variable type inference, which lets you substitute var for variable type whenever you initialize a local variable in the same sentence

// int x = 5; traditionally, you initialize the x to 5 like this

// You are mentioning that you initialize x as an integer value of 5, but there's an explicit way of initializing variables with the var keyword.

// var x = 5;

// Java already knows 5 is an integer value, so no need to mention int unless we need to

// We can do the same with type Ball

// var b1 = new Ball();

// b1 is given type Ball because the variable is assigned an instance of the Ball class

// There are limitations to note about local variable type inference:

// When you use var, you must declare a variable and assign a value in the same statement, so this code won't compile:

// var b1;
// b1 = new Ball();

// TestApp.java:18: error: cannot infer type for local variable b1
//         var b1;
//             ^
//   (cannot use 'var' on variable without initializer)
// 1 error

// var can only be used for local variables. You must still explicitly state the type for class variables.

// After you created a var variable, you can't change its type. This compiler error is:

// var x = 5;
// x = "Hello!";

// TestApp.java:19: error: incompatible types: String cannot be converted to int
//         x3 = "Hello!";
//              ^
// 1 error

// You can use var only for local variables. You can't use it for method parameters, method return types, or class fields.

// Other programming languages say that var is function-scoped, but in Java, var is type-scoped which means that var variables can only take one type at a time.

// Strings are text characters arranged in a line. In Java, strings are reference type, not primitive type because they are defined by the String class.

// Strings are declared and initialized like primitive types, however we use the String keyword to initialize a variable with a string

// String s;
// s = "Hello World";

// Note that in string literals, we use double quotes because single quotes are for character literals

// Like any variable, we can use initializers instead of initializing then declaring

// String s = "Hello World";

// Class and instance variables are automatically initialized to empty strings but local variables aren't. To initialize a local string variable to an empty string, use this statement:

// String s = "";

// Combining strings is called concatenation. Since programmers already know about concatenation, I'm just going to do some statements one by one.

// String hello = "Hello";
// String world = "World";
// String greeting = hello + world;

// Unlike programming languages, they don't insert spaces like expected, because they don't know how to do that. As a result, we have to inset the space inside of the string.

// String hello = "Hello";
// String world = "World";
// String greeting = hello + ", " + world;

// We inserted punctuation as string literals here.

// Explicitly converting primitives to strings introduce us to the toString method. To convert int to String, we use this statement:

// String s = Integer.toString(x);

// NumberFormat allows us to convert strings to primitives, but we'll dig deeper in a later section.

// There's another way to convert string to primitice, and that's by using the parse method like this:

// String x = "10";
// int x = Integer.parseInt(s);

// Parse methods must always use the String parameter and parses must always be in its respective primitive type. Integers become int x = Integer.parseInt("100"); and floats are in float x = Float.parseFloat("19.95").

// Characters don't have parses because characters are characters, not strings.

// Performing operations with different primitives will change the current result to the suitable primitive. In other words, Java follows significant digit rules.

// Casting is similar, but doesn't convert automatically. 

// Casting happens when a variable is assigned to a different type. For example:
// int x = 5;

// double y = 5.0;
// y = x; // this is a widening conversion, so it works

// This example demonstrates narrowing conversion:
// double y = 5.0;
// int x = 5;
// x = y; // this is a narrowing conversion, so it won't work

// x = (int) y; // this is a narrowing conversion, so it works

// Basically, casting is a way of converting a variable to a different type. You can cast any primitive type to another primitive type, but you can't cast reference types to other reference types.

// Casting basically means that we can convert variables to different types with the exception of reference types.

// Boximg and unboxing is the process of converting a primitive type to a reference type and vice versa. For example:
// int x = 1000;
// Integer y = (Integer) x; // this is boxing, converting int to Integer

// Integer wrap = 10;
// System.out.println(wrap);
// int prim = wrap;
// System.out.println(prim); // this is unboxing, converting Integer to int

// The output of this code will be:
// 10
// 10

// In the first line, we are converting the primitive int to a reference type Integer. In the second line, we are converting the reference type Integer to a primitive int. In the third line, we are printing the value of the reference type Integer. In the fourth line, we are printing the value of the primitive int.

// Think of boxing and unboxing as nicknames for wrapping and unwrapping. Basically, Java can unwrap and unwrap values automatically.

// Operators are symbols that perform operations on variables and values. Java has a set of operators that can be used to perform various operations on variables and values. These operators can be classified into several categories, including arithmetic operators, relational operators, logical operators, bitwise operators, assignment operators, and unary operators.
// However, we will only cover the arithmetic operators in this section. The arithmetic operators are used to perform basic mathematical operations such as addition, subtraction, multiplication, and division. The following table lists the arithmetic operators in Java:
// Java has about 40 operators in total.
// The following table lists the arithmetic operators in Java:
// + | Addition | Adds two operands. | x + y | 5 + 3 = 8 |
// - | Subtraction | Subtracts the second operand from the first. | x - y | 5 - 3 = 2 |
// * | Multiplication | Multiplies two operands. | x * y | 5 * 3 = 15 |
// / | Division | Divides the first operand by the second. | x / y | 5 / 3 = 1 |
// % | Modulus | Returns the remainder of the division of the first operand by the second. | x % y | 5 % 3 = 2 |
// ++ | Increment | Increases the value of the operand by 1. | ++x or x++ | x = 5, then ++x = 6 or x++ = 5, then x = 6 |
// -- | Decrement | Decreases the value of the operand by 1. | --x or x-- | x = 5, then --x = 4 or x-- = 5, then x = 4 |

// Here's a section of code that demonstrates the use of arithmetic operators in Java:
// int a = 32, b = 5;
// int c = a + b; // c is 37
// int d = a - b; // d is 27
// int e = a * b; // e is 160
// int f = a / b; // f is 6 (32 / 5 is 6 with remainder 2)
// int g = a % b; // g is 2 (32 / 5 is 6 with remainder 2)
// a++; // a is now 33
// b--; // b is now 4

// Note: for division, the result is truncated. Thus 32 / 5 is 6, not 6.4. If you want to get the decimal value, you need to cast one of the operands to a double or float type. For example:
// double x = 5.5, y = 2.0;
// double m = x + y; // m is 7.5
// double n = x - y; // n is 3.5
// double o = x * y; // o is 11.0
// double p = x / y; // p is 2.75
// double q = x % y; // q is 1.5
// x++; // x is now 6.5
// y--; // y is now 1.0

// Warning: When you divide two integers, the result is also an integer, even if you assign it to a double or float variable. For example:
// int a = 21, b = 6;
// double answer = a / b; // answer is 3.0, not 3.5

// If that's not what you want, you need to cast one of the operands to a double or float type before performing the division. For example:
// int a = 21, b = 6;
// double answer = (double) a / b; // answer is 3.5

// A common way to categorize operators is to use the number of operands they take. For example, unary operators take one operand, binary operators take two operands, and ternary operators take three operands. The following table lists the operators in Java by the number of operands they take:
// The increment and decrement operators can be used for prefix and postfix operations. The prefix increment operator (++) adds 1 to the operand before the expression is evaluated, while the postfix increment operator (++) adds 1 to the operand after the expression is evaluated. The same applies to the decrement operator (--). A prefix operator is placed before the operand, while a postfix operator is placed after the operand like this:
// operator operand // prefix operator
// operand operator // postfix operator

// Binary operators take two operands and perform an operation on them. For example, the addition operator (+) takes two operands and adds them together, the multiplication operator (*) takes two operands and multiplies them together, and comparison operators take two operands and compare them. The syntax for binary operators is as follows:
// operand1 operator operand2

// Ternary operators take three operands and perform an operation on them. Java has only one ternary operator, called the conditional operator ?. The syntax for ternary operators is as follows:
// operand1 ? operand2 : operand3

// In algebra, you can write a number right next to a variable to indicate multiplication. In this case, 4x means 4 times x. In Java, you can't do that. You have to use the * operator to indicate multiplication. For example:
// int x;
// int y = 4x; // this won't compile

// In the command line, the compiler doesn't know what you mean by 4x. It thinks you're trying to declare a variable named 4x, which is not allowed in Java. You have to use the * operator to indicate multiplication. This compiler error is:
// TestApp.java:18: error: illegal start of expression
//         int y = 4x;
//                 ^
// 1 error

// The remainder operator % is used to find the remainder of a division operation. For example, 5 % 2 is 1 because 5 divided by 2 is 2 with a remainder of 1. The remainder operator can be used with any numeric type, including int, long, float, and double.

// All operators, including the arithmetic variety, are treated as seperators in Java. This means that you can use them in any order you like, and they will still work. Any use of white space in an expression is optional. The following two statements are equivalent:
// a = ( (x + 4) * 7 ) / (y * x);
// a=((x+4)*7)/(y*x);

// Just remember, a little bit of white space never hurt anyone. In fact, it makes your code easier to read. So use it when you can.

// When you divide two integers, the result is an integer. For example, 5 / 2 is 2, not 2.5. If you want to get the decimal value, you need to cast one of the operands to a double or float type.

// If you want to know what the remainder is when you divide two integers, you can use the modulus operator (%). For example, 5 % 2 is 1, because 5 divided by 2 is 2 with a remainder of 1. The modulus operator can be used with any numeric type, including int, long, float, and double.

// For example, the MarblesApp.java program demonstrates the use of the modulus operator to determine a certain number of marbles to give away and a certain number of children to give them to. The program uses the modulus operator to determine how many marbles are left over after dividing them among the children. It also uses the division operator to determine how many marbles each child will receive. The program then prints the results to the console.

// In a + b * c, the multiplication operator (*) has a higher precedence than the addition operator (+). This means that the multiplication operation is performed first, and then the addition operation is performed. The result of the expression is the same as if you had written (a + (b * c)).

// The precedence of operators is important because it determines the order in which operations are performed. If you want to change the order of operations, you can use parentheses to group operations together. For example, (a + b) * c will add a and b together first, and then multiply the result by c.

// With double or float types, the result of the division operation is a double or float value. For example, 5.0 / 2.0 is 2.5, not 2.0. If you want to get the integer value, you need to cast one of the operands to an int type.

// int a = 5, b = 6, c = 7;
// int d1 = a * b /c; // d1 is 4
// int d2 = a * (b / c); // d2 is 0

// The urnary plus and minus operators are used to indicate the sign of a number. The unary plus operator (+) indicates that a number is positive, while the unary minus operator (-) indicates that a number is negative.

// For example, +5 is positive 5, while -5 is negative 5. The unary plus operator is optional, so you can omit it if you want. For example, 5 is the same as +5.

// int a = 3, b = 4, c = 5;
// int d = a * -(b + c); // d is -27

// Here, the unary minus operator is used to negate the result of the addition operation. The result of the addition operation is 9, and the unary minus operator negates it to -9. The multiplication operation is then performed, resulting in -27.

// Adding and subracting 1 to a variable is a common operation in programming. In Java, you can use the increment operator (++) to add 1 to a variable, and the decrement operator (--) to subtract 1 from a variable. For example:

// a++ // increments a by 1
// a-- // decrements a by 1

// Note that you can only increment or decrement a variable, not a literal value. For example:
// 5++ // this won't compile
// 5-- // this won't compile

// Thus, the compiler will spit out an error like this:
// TestApp.java:18: error: unexpected type
//         5++;
//         ^
//   required: variable
// 1 error

// 