package forassignment1;

public class CommonNumbers {
    public static void main(String[] args) {
        int arr [] = {2,4,6,8,9};
        int arr1 [] = {8,6,3,2,7};

        int num =0;
        for(int i=0; i<arr.length; i++){
            for(int j =0; j<arr.length; j++){
                if(arr[i] == arr1[j]){
                    System.out.println("Common number is "+arr[i]);
                }
            }
        }
    }
}
