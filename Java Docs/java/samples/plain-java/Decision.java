import java.util.Scanner;

public class Decision {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your age: ");

        int age = scanner.nextInt();

        if (age >= 18 && age <= 65) {
            System.out.println("Your age is valid: " + age);
        } else {
            System.out.println("Not a valid age.");
        }

        scanner.close();
    }
}
