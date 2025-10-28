package ForAssignments;

public class InvertedTriangle {
    public static void main(String[] args) {
        //Here we have provided the rows count
        int rows = 4;

        //For loop for the iteration
        for (int i = rows; i >= 1; i--) {  //i for rows - here we have intialize the value of i equal to rows count
            for (int j = 1; j <= i; j++) { //j for the columns -
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
