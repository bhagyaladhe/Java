package Lecture22;

// Final class - we are not able to extend the final class
final class Animal {
    // Final variable - we cannot assign the final variable
    final int legs = 4;

    // Final method - we cannot overriden the final method
    final void walk() {
        System.out.println("Animals have " + legs+" legs");
    }
}
