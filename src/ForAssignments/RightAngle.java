package ForAssignments;

public class RightAngle {

    public static void main(String[] args) {
        //Here we are providing the row count
        int rows = 6;

        //For loop for perforimg iteration
        for (int i = 1; i <= rows; i++) {      //i for rows, here i will perform iteration till row count
            for (int j = 1; j <= i; j++) {     //j for columns, here j will perform iteration till i count or row count as we declaring j as j<=i
                System.out.print("* ");        //here we are printing * and we have removed the ln as we have to print the * in one row of each itration
            }
            //here we are giving the priting statment as we know after completing the one iteration we have print another iteration on next line
            System.out.println();
        }
    }
}
