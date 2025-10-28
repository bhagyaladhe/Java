package Package1;

public class MinAndMax2ndWithMethod {
    public static void main(String[] args) {
        int[] arr = {7, 9, 3, 2, 3, 5};
        int secondMax = findSecondMax(arr);
        System.out.println("Second maximum number is " + secondMax);
    }

    public static int findSecondMax(int[] arr) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if (arr[i] > secondMax && arr[i] != max) {
                secondMax = arr[i];
            }
        }

        return secondMax;
    }
}

