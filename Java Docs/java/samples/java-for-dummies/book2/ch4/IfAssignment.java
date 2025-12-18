public class IfAssignment {
    public static void main(String[] args) {
        int i;
        if (i = 5) {
            System.out.println("This will result in endless recursion or a compilation error.");
        }
    }
}
