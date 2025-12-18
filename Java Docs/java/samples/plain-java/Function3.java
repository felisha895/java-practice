// Java file with three functions with each having 6 parameters

public class Function3 {
    static String maleInfo(String name, int age, String city, String profession, double height, double weight) {
        String info = "Name: " + name + ", Age: " + age + ", City: " + city + ", Profession: " + profession + ", Height: " + height + "m, Weight: " + weight + "lbs";
        return info;
    }
    static String femaleInfo(String name, int age, String city, String profession, double height, double weight) {
        String info = "Name: " + name + ", Age: " + age + ", City: " + city + ", Profession: " + profession + ", Height: " + height + "m, Weight: " + weight + "lbs";
        return info;
    }
    static String traitInfo(String trait, int number, String info, String story, String numberOfSequels, String orderOfApperance) {
        String info1 = "Trait name is " + trait + ". ";
        String info2 = " It is the " + number + "rd trait of the 69 Trait Realm. "; 
        String info3 = info;
        String info4 = story;
        String info5 = numberOfSequels;
        String info6 = orderOfApperance;
        String finalInfo = info1 + info2 + info3 + info4 + info5 + info6;
        return finalInfo;
    }
    public static void main(String[] args) {
        String info1 = "It is a trait about technology, enginnering, and programming. ";
        String info2 = "The creator follows 2 lecture professionals named Consolas and Lucida. Both of them teach the creator about computers and how they apply to the 69 Trait Realm. ";
        String info3 = "This trait has 69 sequels. ";
        String info4 = "Consolas appears in Computations 1-34. Lucida appears in Computations 35-69. ";

        System.out.println(maleInfo("Consolas Utilitatem", 45, "69 Trait Realm", "Programming Lecturer", 6.5, 180.0));
        System.out.println(femaleInfo("Lucida Konsuru", 35, "69 Trait Realm", "Operating System Lecturess", 6.0, 150.0));
        System.out.println(traitInfo("Computation", 63, info1, info2, info3, info4));
    }
}
