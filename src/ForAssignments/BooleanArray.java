package ForAssignments;

public class BooleanArray {
    public static void main(String[] args) {
        BooleanArray status = new BooleanArray(); //Created the object for calling the non static method
        status.evenOdd();
    }

        void evenOdd(){
            //Creating the 1D array for boolean datatype
            boolean [] isEven = {false,true,true,false};

            //For loop to perform the iteration
            //In for I have initialize the i from 0 because index start from '0'
            //Here condition is provided as i<isEven.length as I have taken the 'i' is less than length
            //If in condition if I will took the i<=isEven.length then need to -1 from the length because it will extend the size of array by one
            for(int i=0; i<isEven.length; i++){

                //Here I have given the value as i because I want check the number is even or not at each index
                System.out.println("Number is even for "+i+" is "+isEven[i]);
        }
    }
}
