package ForAssignments;

public class SwappingWithThirdVariable {

    public static void swapWithThird(int a, int b){

        int temp = a; //10
        a = b;    //20
        b = temp;  //10

        System.out.println("After swapping the numbers are " + "a :" + a + " and b :" + b );
    }
    public static void main(String[] args) {

        swapWithThird(10,20);
    }
}
