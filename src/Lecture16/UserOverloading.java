package Lecture16;

public class UserOverloading {

    //Method with no argument
    void show(){
        System.out.println("------Program for the Method Overloading------");
        System.out.println("Method with no argument");
    }

    //Method with number of the argument
    void show(int studentCount, int absentCount){

        System.out.println("Out of "+studentCount+ ", "+absentCount+ " students are absent");
    }

    //Method types of arguments
    void show(String studentName, int rollNum, char grade){
        System.out.println(studentName + ", " +rollNum  + ", " + grade);
    }

    //Method order of arguments
    void show(char grade, String studentName, int rollNum){
        System.out.println(grade + ", " + studentName + ", " + rollNum);
    }

    public static void main(String[] args) {
        UserOverloading over = new UserOverloading();
        over.show();
        over.show(78,5);
        over.show("Raghav",33,'A');
        over.show('B', "Mandar", 33);

    }

}
