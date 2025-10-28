package ForAssignments;

public class CharArray {

    public static void main(String[] args) {
        studentGrades(); //Calling of static method or function
    }
    public static void studentGrades(){

        //Creating the 1D array for char datatype
        char [] grades = {'A','B','C','D','F'};

        //For loop to perform the iteration
        //In for I have initialize the i from 0 because index start from '0'
        //Here condition is provided as i<grades.length as I have taken the 'i' is less than length
        //If in condition if I will took the i<=grades.length then need to -1 from the length because it will extend the size of array by one
        for(int i=0; i<grades.length; i++){
            System.out.println("Student grades for index "+i+" is "+grades[i]);

        }

    }
}
