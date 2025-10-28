package forassignment1;

public class CreationDeclarationIntialization {

    public static void main(String[] args) {
       //2D Array Creation, Declaration, Initialization
        int[][] array;            //Array creation
        array = new int[2][3];    //Array initialization
        array[0][0]=10;           //Array declaration
        array[0][1]=20;
        array[0][2]=30;
        array[1][0]=40;
        array[1][1]=50;
        array[1][2]=60;

        //Combine 2D array creation
        int [][] arrayTwo = {{10,20,30},{40,50,60}};

        String[][] arrayStr;            //Array creation
        arrayStr = new String[2][1];    //Array initialization
        arrayStr[0][0]="Manshri";       //Array declaration
        arrayStr[1][0]="Daisy";

        //1D Array Creation, Declaration, Initialization
        int[] arrayOne;            //Array creation
        arrayOne = new int[2];
        arrayOne[0]=10;
        arrayOne[1]=20;

        //Combine 1D array creation
        int [] arrayOneD = {10,20,30,40,50,60};
    }
}
