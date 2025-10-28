package ForAssignments;

public class PalindromeWithoutFunction {
    public static void main(String[] args) {
        int number = 86768;
        int original = number;
        int rev = 0;

        while (number != 0) {
            int num = number % 10;
            rev = rev * 10 + num;
            number /= 10;
        }

        if (original == rev) {
            System.out.println(original + " is a Palindrome.");
        } else {
            System.out.println(original + " is not a Palindrome.");
        }
    }
}
