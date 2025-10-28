package Lecture22;

// class Lion extends Animal {} // Cannot extend final class
public class FinalDemo {
    public static void main(String[] args) {
        Animal v = new Animal();
        v.walk();

        // v.legs = 5; // Cannot assign a value to final variable
    }
}
