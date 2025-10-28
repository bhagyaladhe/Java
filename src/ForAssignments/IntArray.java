package ForAssignments;

public class IntArray {

    public static void main(String[] args) {

        //Creating the 1D array for int datatype
        int[] studentRoleNumber = {31,32,33,34,35};

        //For loop to perform the iteration
        //In for I have initialize the i from 0 because index start from '0'
        //Here condition is provided as i<studentRoleNumber.length as I have taken the 'i' is less than length
        //If in condition if I will took the i<=studentRoleNumber.length then need to -1 from the length because it will extend the size of array by one
        for(int i=0; i<studentRoleNumber.length; i++){
            System.out.println("Student role number for "+i+" is "+studentRoleNumber[i]);
        }
    }
}
