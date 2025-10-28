package ForAssignments;

public class SwappingWithoutThirdVariable {

    public static void swapWithoutThird(int a, int b){

        a = a+b; //30
        b = a-b; //10
        a = a-b; //20

        System.out.println("After swapping the numbers are " + "a :" + a + " and b :" + b );
    }
    public static void main(String[] args) {
        swapWithoutThird(30, 40);

    }
}
