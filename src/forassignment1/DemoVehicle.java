package forassignment1;

public class DemoVehicle {
    public static void main(String[] args) {
        Vehicle car = new Car();  //Giving the reference of the parent class and creating the object for child class
        car.start();              //Calling of the override methods
        car.stop();

    }
}
