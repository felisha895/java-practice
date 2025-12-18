// A seprate file declaring the Greeter class that represents a Greeter object that displays a hello message on the console

/* public class Greeter {
    public void sayHello() {
        System.out.println("Hello World");
    }
} */

// We've replaced the old class with a new version of it, so it can display a hello message in a dialog box

import javax.swing.JOptionPane;

public class Greeter {
    public void sayHello() {
        JOptionPane.showMessageDialog(null, 
            "Hello World", "Greeter", 
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}