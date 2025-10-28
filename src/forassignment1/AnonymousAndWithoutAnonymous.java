package forassignment1;

public class AnonymousAndWithoutAnonymous {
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
       //Without anonymous
        String[][] arrayTwo = new String[2][1];
        arrayTwo[0][0] = "Manshri";
        arrayTwo[1][0] = "Daisy";
        functionFor2D(arrayTwo);

        int[] arrayOne = {10, 20, 30, 40, 50, 60};
        functionFor1D(arrayOne);
        //With anonymous calling using function
        functionFor2D(new String[][] {
                {"Yash"},
                {"Mandar"}
        });
        functionFor1D(new int[] {100, 200, 300});
    }
}
