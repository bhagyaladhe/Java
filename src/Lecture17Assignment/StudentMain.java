package Lecture17Assignment;

public class StudentMain {
    public static void main(String[] args) {
        //Using parameterized constructor
        Student stu1 = new Student("Bhagyashri", 333);
        stu1.display();

        //Using default constructor with this()
        Student stu2 = new Student(); // calls default constructor
        stu2.display();

        //Returning object using this
        Student stu3 = new Student("Manshri", 111);
        stu3.display();


    }
}
