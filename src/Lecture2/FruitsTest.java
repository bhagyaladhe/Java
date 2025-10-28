package Lecture2;

public class FruitsTest {

    public static void main(String[] args) {
        Fruits test= new Fruits();                            //Object creation for non-static method
        test.taste();                                         //Calling method
        System.out.println("Fruit name is:"+test.name);       //Accessing variable
        Fruits.colour();                                      //Calling method

    }
}
