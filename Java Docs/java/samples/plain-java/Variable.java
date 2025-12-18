public class Variable {
    public static void main(String[] args) {
        int x = 69;
        double y = 3.14;
        char letter = 'C';
        boolean oneValue = false;
        String z = "The";

        String fullString = z + " " + letter;
        double finalValue = x - y;
        boolean booleanName = oneValue;

        String finalDraft = fullString + " " + finalValue + " " + booleanName;

        System.out.println(finalDraft);
    }
}
