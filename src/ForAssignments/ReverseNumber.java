package ForAssignments;

public class ReverseNumber {
    public static void main(String[] args) {
        int num = 6776;
       // int originalNum = num;
        int rev = 0;

        while (num != 0) {
            int number = num % 10;

            rev = rev * 10 + number;
            num = num / 10;
        }
        System.out.println("Reverse number " +rev  );
        if(rev == num){
            System.out.println("It is a palindrome");
        }else{
            System.out.println("It is not a palindrome");
        }

    }
}
