// public class HelloApp {
//     public static void main(String[] args) {
//         System.out.println("Hello World");
//     }
// }

// A new version containing more classes

// public class HelloApp {

//     static String helloMessage; // using String helloMessage won't compile because it's an instance, not a class; in other words, it can only be a class if it's static

//     public static void main(String[] args) {
//         helloMessage = "Hello World";
//         System.out.println(helloMessage);
//     }
// }

// Here's an updated version, putting String helloMessage inside of the access modifier

public class HelloApp {
    public static void main(String[] args) {
        String helloMessage; // Putting this instance inside the access modifier will make it a local variable, but classes won't compile unless it's outside of the access modifier
        helloMessage = "Hello World";
        System.out.println(helloMessage);
    }
}