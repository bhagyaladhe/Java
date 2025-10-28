package ForAssignments;

public class ReverseNumberWithoutFunction {
    public static void main(String[] args) {
        int number = 2545638;
        int rev = 0;

        while (number != 0) {
            int num = number % 10;
            rev = rev * 10 + num;
            number = number/ 10;
        }
        System.out.print("Reversed number: " + rev);
    }
}
