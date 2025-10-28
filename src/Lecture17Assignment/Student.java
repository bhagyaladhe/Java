package Lecture17Assignment;
public class Student {
    String name;
    int id;

    //Current class instance variable - Parameterised Constructor
    Student(String name, int id) {
        this.name = name; // refers to instance variable
        this.id = id;
    }

    // To call another constructor in the same class - Default constructor non parameterised - Constructor Chaining
    Student() {
        //This is a default constructor
        this("MandarDefault", 87); // calls the parameterized constructor
       // this("Default", 0);         //not able to call another parameterized constuctor
    }

    //To return the current object - Method chaining
    Student getStudent() {
        return this; // returns current object
    }

    void display() {
        System.out.println("Name: " + this.name + ", ID: " + this.id);
    }
}
