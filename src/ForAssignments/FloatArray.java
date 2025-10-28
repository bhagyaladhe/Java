package ForAssignments;

public class FloatArray {

    public static void main(String[] args) {

        //Creating the 1D array for float datatype
        float [] studentPercentage = {78.23f, 67.68f, 87.56f, 70.00f, 65.34f};

        //For loop to perform the iteration
        //In for I have initialize the i from 2 because i want 2 nd index student percentage and also added the datatype of i as int because '2' is integer value
        //Here condition is provided as i<=studentRoleNumber.length-1 as I have taken the 'i' is less than and equal to length because it will extend the size of array by one
        for(int i = 2; i<=studentPercentage.length -1; i++){

            //Here I have given the value as 2 because I want the percentage of student at index 2
            System.out.println("Student percentage for index "+i+" is "+studentPercentage[2]);
            break;

        }

    }
}
