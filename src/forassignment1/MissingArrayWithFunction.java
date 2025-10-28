package forassignment1;

public class MissingArrayWithFunction {


    public static int missingNumber(int[] arr, int n) {
        int expectedSum = n * (n + 1) / 2;
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        return expectedSum - sum;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3 ,4, 6, 7};
        int n = arr.length+1;
        int missNum = missingNumber(arr, n);
        System.out.println("The missing number is: " + missNum);
    }
}
