package Lecture21;

//Concrete class
public class Thar extends Audi implements Vehicle {

    public static void main(String[] args) {
        Thar thar = new Thar();
        thar.drive();
        thar.eat();
    }

    //Overrided method from Vehicle Interface
    public void drive(){
        System.out.println("Smooth for driving");
    }

    //Overrided method from Audi abstract class
    void eat() {
        System.out.println("Petrol");
    }
}
