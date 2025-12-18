// 5 functions, 4 parameters each with a loop inside each function

public class Function5 {
    static int addNumbers(int a, int b, int c, int d) { // For loop
        int number = 0;
        for (int i = 0; i > 10; i++) {
            number += (a + b + c + d);
        }
        return number;
    }
    static int subtractNumbers(int a, int b, int c, int d) { // While loop
        int number = 0;
        while (number < 10) {
            number += (a - b - c - d);
        }
        return number;
    }
    static int multiplyNumbers(int a, int b, int c, int d) { // Do-while loop
        do {
            a *= b * c * d;
        } while (a < 1000);
        return a;
    }
    static int divideNumbers(int a, int b, int c, int d) { // For-each loop
        int[] numbers = {a, b, c, d};
        int number = 0;
        for (int num : numbers) {
            number += (a / b / c / d);
            System.out.println(num);
        }
        return number;
    }
    static int modulusNumbers(int a, int b, int c, int d) { // Nested loop
        int number = 0;
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                number += (a % b % c % d);
            }
        }
        return number;
    }
    public static void main(String[] args) {
        System.out.println("Addition Result: " + addNumbers(20, 10, 5, 2));
        System.out.println("Subtraction Result: " + subtractNumbers(20, 10, 5, 2));
        System.out.println("Multiplication Result: " + multiplyNumbers(20, 10, 5, 2));
        System.out.println("Division Result: " + divideNumbers(20, 10, 5, 2));
        System.out.println("Modulus Result: " + modulusNumbers(20, 10, 5, 2));
    }
}
