package package2;

public class SwapUsingThird {
    public static void main(String[] args) {
        int a = 20;
        int b = 10;

        System.out.println("Before swapping " +a+ " " +b);
        int temp = a;
        a=b;
        b=temp;

        System.out.println("After swapping " +a+ " " +b);

    }
}
