// Java file that uses two functions with 4 parameters for each one

public class Function2 {
    static String add(int num1, int num2, int num3, int num4) {
        int numberAdd = num1 + num2 + num3 + num4;
        String addOutput = num1 + " + " + num2 + " + " + num3 + " + " + num4 + " = " + numberAdd;
        return addOutput;
    }
    static String multiply(int num1, int num2, int num3, int num4) {
        int numberMultiply = num1 * num2 * num3 * num4;
        String multiplyOutput = num1 + " * " + num2 + " * " + num3 + " * " + num4 + " = " + numberMultiply;
        return multiplyOutput;
    }
    public static void main(String[] args) {
        System.out.println(add(2, 3, 4, 5));
        System.out.println(multiply(2, 3, 4, 5));
    }
}
