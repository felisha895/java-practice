package ch5;

public class CountBothWays {
    public static void main(String[] args) {
        int a, b;
        for (a = 1, b = 10; a <= 10; a++, b--) {
            System.out.println(a + " " + b);
        }
    }
}

// You can gang your for loops by using more than one condition at the same time within one expression.
// However, there are some rules to follow when ganging for loops:
// 1. You can initialize more than one variable within the initialization section of the for loop by separating them with commas.
// 2. You can use only one condition with the second expression. More than one condition will override the previous one.
// 3. You can increment more than one variable within the counter section of the for loop by separating them with commas.
// 4. All the variables you initialize must be of the same type.