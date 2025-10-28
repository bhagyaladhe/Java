package Lecture22;

public class StaticDemo {

    // Static variable - shared by all objects means if create many object then value of variable is same
    static int count = 100;
    int a = 78;

    // Static block - executes once when class is loaded
    static {
        System.out.println("Static block execute when Class Loaded");
    }

    // Static method - can be called without object
    static void showCount() {
        System.out.println("Object count: " + count);
    }

}
