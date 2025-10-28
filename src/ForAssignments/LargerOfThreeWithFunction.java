package ForAssignments;

public class LargerOfThreeWithFunction {
    void compareThree(int a, int b, int c){
        if(a>b){
            System.out.println(a+ ": a is the largest number");
        } else if (b>c) {
            System.out.println(b+ ": b is the largest number");
        }else{
            System.out.println(c+ ": c is the largest number");
        }
    }
    public static void main(String[] args) {
        LargerOfThreeWithFunction largest = new LargerOfThreeWithFunction();
        largest.compareThree(34,67,90);
    }
}
