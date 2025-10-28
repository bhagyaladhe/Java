package Package1;

public class ArrayUtility {
    //Program for bubble sort
    void bubbleSort(){
        int[] arr = {3, 24, 5, 12, 42, 51, 70};
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];  //24
                    arr[j] = arr[j + 1];  //5
                    arr[j + 1] = temp;  //24
                }
            }
        }
        for (int value : arr) {
            System.out.print( value + " ");
        }
    }

    //Program for linear search
    public static void linearSearch(){
        char[] arr = {'B','H','U','R'};
        char letter = 'H';
        int index = -1;

        for(int i=0; i<arr.length; i++){
            if (arr[i] == letter){ //H == H
                index=i;
            }
        }
        System.out.println();
        System.out.println("Letter at index "+ index);
    }

    //Program for Min and Max search
    public static void minAndMax(){
        int [] arr = {7,9,3,2,3,5};
        int max = 1;
        int min = 11;

        for(int i = 0; i< arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
            }
            if(arr[i]<min){
                min = arr[i];
            }
        }
        System.out.println("Maximum number is " +max);
        System.out.println("Minimum number is " +min);
    }

    //2nd Min and Max
    public static void secondMinAndMac(){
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

    //Duplicate of Array
    public static void duplicateArray(){
        int [] arr ={2,3,4,3,4,6,8};

        for(int i=0; i<arr.length; i++){
            for(int j= i+1; j<arr.length; j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]+ " is the duplicate number");
                }
            }
        }
    }
}





