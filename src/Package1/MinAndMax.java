package Package1;

public class MinAndMax {
    public static void main(String[] args) {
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
}
