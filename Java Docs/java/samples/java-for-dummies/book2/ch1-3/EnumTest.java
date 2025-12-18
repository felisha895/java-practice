public class EnumTest {
    public enum CardSuit {
        HEARTS, DIAMONDS, CLUBS, SPADES; // Enum constants representing the four suits of a standard deck of playing cards
    }
    public static void main(String[] args) {
        CardSuit suit; // Declaring a variable of the CardSuit enum type
        suit = CardSuit.HEARTS; // Assigning the HEARTS constant to the suit variable
        System.out.println("The suit is: " + suit); // Printing the value of the suit variable to the console
    }
}

// Thus, the output:
// The suit is: HEARTS