package forassignment1;
public class TwoArrayWithForAndForeach {
    public static void main(String[] args) {
        int[][] array;            //Array creation
        array = new int[2][2];    //Array initialization
        array[0][0] = 10;           //Array declaration
        array[0][1] = 20;
        array[1][0] = 40;
        array[1][1] = 50;
        //2D array printing with for loop
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
        //2D array printing with For each loop
        for (int[] a : array) {
            for (int value : a) {
                System.out.print(value + " ");
            }
            System.out.println();

        }
    }
}