package ch5;

public class CountToTenErrorFixed {
    public static void main(String[] args) {
        int i;
        for (i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        System.out.println("The final value of i is " + i);
    }
}

// To fix the error, all we needed to do was initialize variable i globally.
// This means that we don't have to use int for the initialization expression within the for loop. We just reassigned it to value 1.
// Because variable i is globally scoped, an error isn't thrown anymore.