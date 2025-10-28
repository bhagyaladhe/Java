package Package1;

public class DuplicateWithFunction {
    public static void main(String[] args) {
        int [] arr ={2,3,4,3,4,6,8};
        duplicate(arr);

    }
    public static void duplicate(int [] arr){

        for(int i=0; i<arr.length; i++){
            for(int j= i+1; j<arr.length; j++){
                if(arr[i]==arr[j]){
                    System.out.println(arr[i]+ " is the duplicate numbers");
                }
            }
        }
    }
}
