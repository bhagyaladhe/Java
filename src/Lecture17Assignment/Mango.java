package Lecture17Assignment;

public class Mango extends Fruits {

    String name = "Child Mango Class";

    //call superclass constructor - use as super();
    Mango() {
        super(); // always write first
        System.out.println("Constructor for thr Mango child class");
    }

    // use as a super.method() to call superclass method
    void showInfo() {
        super.displayInfo();
        System.out.println("Hello I am a Mango child class");
    }

    // use as a super.variable to access superclass variable
    void printNames() {
        System.out.println("Superclass name: " + super.name);
        System.out.println("Subclass name: " + this.name);
    }

}
