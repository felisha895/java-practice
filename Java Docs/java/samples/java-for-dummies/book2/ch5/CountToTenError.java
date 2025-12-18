package ch5;

public class CountToTenError {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        System.out.println("The final value of i is " + i);
    }
}

// Unlike while and do-while loops the variable is initialized within the for loop. As a result, variable i is locally scoped.
// Because of this, variable i can't be globally accessed at the end of the loop and will throw out a compiler error.