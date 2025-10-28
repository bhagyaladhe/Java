package package2;

public class SwapWithoutThird {
    public static void main(String[] args) {
        int a = 20;
        int b = 10;
        System.out.println("Before swapping " +a+ " " +b);


        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping " +a+ " " +b);


    }
}
