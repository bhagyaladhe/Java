package ForAssignments;

public class Calculator {
    public static void main(String[] args) {
        int a = 20;
        int b = 10;
        char opr = '+';

        switch (opr){
            case '+':
                System.out.println("Addition of the a+b: " + (a+b));
                break;
            case '-':
                System.out.println("Subtraction of the a-b: " + (a-b));
                break;
            case '*':
                System.out.println("Multiplication of the a*b " + (a*b));
            case '/':
                if (b != 0)
                    System.out.println("Result: " + (a / b));
                else
                    System.out.println("Cannot divide by zero");
                break;
            default:
                System.out.println("Invalid operator");

        }
    }
}
