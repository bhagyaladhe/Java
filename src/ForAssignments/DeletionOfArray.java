package ForAssignments;

public class DeletionOfArray {

    public static void main(String[] args) {
        String[] arr = {"Manshri","Yash","Athang","Kaivalya"};

        for(int i =2; i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }

        for(int i =0; i<arr.length-1;i++){
            System.out.print(arr[i] + " ");
        }
    }
}
