package Package1;

public class LoopsUtility {

    //Program for printing the the Table
    public void printTable(int num) {
        System.out.println("Print Table");
        int value;
        for (int i = 1; i <= 10; i++) {
            value = num * i;
            System.out.println(value);
        }
    }

    //Program for factorial number
    public void printFactorial(int num) {
        int fact = 1;
        for (int i = 1; i <= num; i++) {
            fact = fact * i;
        }
        System.out.println("Factorial of " + num + ": " + fact);
    }

    //Program for the Reverse Number
    public static void printReverseNumber(int num) {
        int rev = 0;
        while (num != 0) {
            int number = num % 10;
            num = num / 10;
            rev = rev * 10 + number;
        }
        System.out.println("Reversed number: " + rev);
    }

    //Program for the Palindrome Number
    public static void printPalindromeNumber(int num) {
        int rev = 0;
        int original = num;
        while (num != 0) {
            int number = num % 10;
            num = num / 10;
            rev = rev * 10 + number;
        }
        if (original == rev) {
            System.out.println(original + " is a Palindrome number");
        } else {
            System.out.println(original + " is not a Palindrome number");
        }
    }

    //Program for the Prime Number
    public static void checkPrime(int num){
        boolean isPrime = true;
        for(int i=2; i<num; i++){
            if(num % i == 0){
                isPrime = false;
                break;
            }
        }
        if (isPrime)
            System.out.println(num + " is a prime number.");
        else
            System.out.println(num + " is not a prime number.");
    }

    //Program for star pattern
    public static void starPattern(int star){
        for(int i = 1; i<=star; i++){
            for(int j=1; j<=star; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    //Program for Right Angle
    public static void rightAngle(int star){
        for(int i = 1; i<=star; i++){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    //Program for Inverted Right Angle
    public static void invertedRightAngle(int star){
        for(int i = star; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}