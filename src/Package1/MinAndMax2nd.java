package Package1;

public class MinAndMax2nd {
    public static void main(String[] args) {
        int [] arr = {7,9,3,2,3,5};
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        for(int i = 0; i< arr.length; i++){
            if(arr[i]>max){
                secondMax = max;
                max = arr[i];
            }
            if(arr[i]>secondMax && arr[i] != max ){
                secondMax = arr[i];
            }
        }
        System.out.println("Second maximum number is " +secondMax);
        System.out.println("Maximum number is " +max);

    }
}

