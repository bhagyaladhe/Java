package forassignment1;

public class MissingNumbers {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3,4, 5, 6,8};
        int n = arr.length+1;
        int expectedSum = n * (n + 1) / 2;
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }

        System.out.println("The missing number is: " + (expectedSum - sum));
    }
}
