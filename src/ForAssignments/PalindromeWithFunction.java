package ForAssignments;

public class PalindromeWithFunction {
    public static boolean palindrome(int n) {
        int original = n;
        int rev = 0;

        while (n != 0) {
           // int num  = n % 10 ;
            rev = rev * 10 + n % 10;
            n /= 10;
        }
        return original == rev;
    }
    public static void main(String[] args) {
  int number = 2332;
        if (palindrome(number)) {
            System.out.println(number + " is a Palindrome.");
        } else {
            System.out.println(number + " is not a Palindrome.");
        }
    }
}
