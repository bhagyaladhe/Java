package forassignment1;
public class FunctionsForOneDAndTwoD {
    public static void functionFor2D(String[][] arr) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void functionFor1D(int[] arr) {
        for (int a : arr) {
            System.out.print(a + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        String[][] arrayTwo;
        arrayTwo = new String[2][1];
        arrayTwo[0][0]="Manshri";
        arrayTwo[1][0]="Daisy";

        int [] arrayOne = {10,20,30,40,50,60};

        functionFor2D(arrayTwo);

        functionFor1D(arrayOne);
    }
}
