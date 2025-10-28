package forassignment1;

public class LinearWithFunction {
    public static void main(String[] args) {
        int[] arr = {3, 24, 5, 12, 42, 51, 70};
        int index = linear(arr, 12);  //passing the value which need to search using method name
        System.out.println("Number at index "+ index);

    }

    public static int linear(int [] arr, int number) {
        int index = -1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number) {
                index = i;
            }
        }
        return index;
    }

}
