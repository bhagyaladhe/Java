package JavaProgram;

import Lecture22.Main;

public class ReverseString {
    public static void main(String[] args) {
        //predefined input
        String original = "Hello, World!";

        //Variable to store thr revenrsed string
        String reversed ="";

        // Loop through the original string in reverse order
        for(int i=original.length()-1; i>=0; i--){
            reversed= reversed+original.charAt(i);

        }
        // Print the result
        System.out.println("Original String: " + original);
        System.out.println("Reversed String: " + reversed);

    }
}
