package ch5;

public class ExpressionGanging {
    public static void main(String[] args) {
        System.out.println("We are go for launch in T-minus ");
        for (int count = 10; count >= 0; System.out.println((count == 8) ? "Ignition sequence start!" : count + "..."), count--);
        System.out.println("All engines running!");
        System.out.println("Liftoff! We have a liftoff!");
    }
}

// Same as LaunchControl, but the initial for loop has been converted to a ganged and tersed for loop
// Note that I had to use the tertiary kind of if statement because regular if statements are not allowed in a loop expression
