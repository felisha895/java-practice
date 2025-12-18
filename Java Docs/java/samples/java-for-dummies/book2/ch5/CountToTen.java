package ch5;

public class CountToTen {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
    }
}

// This program demonstrates a for loop.
// For loops are common in Java development. This is due to the simplicity of the block.
// For loops are called "counter" loops because it simply states how many iterations your loop will have.
// In this example here, the variable i is initialized to 1 and the condition is that the loop will terminate if variable i is greater than 10.
// There's a third statement within the for that variable i will increment every iteration.
// The loop is basically telling the computer:
// "For variable i that is equal to 1, continue looping until you get to 10."
// The syntax here is this:
/*
    for (initialization; condition; counter) {
        statement;
    }
*/
// Thus, the output will be:
/*
    1
    2
    3
    4
    5
    6
    7
    8
    9
    10
*/