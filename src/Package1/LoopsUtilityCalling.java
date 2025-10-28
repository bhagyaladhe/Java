package Package1;

public class LoopsUtilityCalling {
    public static void main(String[] args) {
        //Object creation for non static method
        LoopsUtility loopsUtility = new LoopsUtility();
        //Print Table
        loopsUtility.printTable(4 );
        //Print Factorial
        loopsUtility.printFactorial(5);
        //Print Reverse Number
        LoopsUtility.printReverseNumber(48768);
        //Print Number is Palindrome or not
        LoopsUtility.printPalindromeNumber(23432);
        //Print Number is Prime or not
        loopsUtility.checkPrime(11);
        //Star pattern
        LoopsUtility.starPattern(4);
        //Right Angle star pattern
        LoopsUtility.rightAngle(4);
        //Inverted Right Angle star pattern
        LoopsUtility.invertedRightAngle(4);

    }
}
