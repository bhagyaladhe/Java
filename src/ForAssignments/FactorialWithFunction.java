package ForAssignments;

public class FactorialWithFunction {
    public static int factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact =fact* i;   //fact *= 1
        }
        return fact;
    }

    public static void main(String[] args) {
        int number = 8;
        int result = factorial(number);
        System.out.println("Factorial of " + number + " is: " + result);
    }
}
