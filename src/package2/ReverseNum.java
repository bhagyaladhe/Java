package package2;

public class ReverseNum {
    public static void main(String[] args) {
        int num = 23232;
        int original = num;
        int reveresed = 0;

        while(num!=0){
            int number = num%10;
            num = num/10;
            reveresed = reveresed*10+number;
        }

        System.out.println("Reverse number is "+reveresed);

        if (reveresed == original){
            System.out.println("Number is a palindrome");
        }
        else {
            System.out.println("Number is not a palindrome");
        }
    }
}
