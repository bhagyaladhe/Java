package Lecture2;

public class ArithmeticOperator {

    public static void main(String[] args) {
        arithmeticOperators();
        //relationalOperators();
        //logicalOperators();
       // bitwiseOperators();
        //assignmentOperators();
        //unaryOperators();
        //ternaryOperator();
    }

    static void arithmeticOperators() {
        int a = 10, b = 5;
        System.out.println("=== Arithmetic Operators ===");
        System.out.println("a + b = " + (a + b));            //15
        System.out.println("a - b = " + (a - b));            //5
        System.out.println("a * b = " + (a * b));            //50
        System.out.println("a / b = " + (a / b));            //2
        System.out.println("a % b = " + (a % b));            //0
        System.out.println("\n Challenge: What is the result of (15 + 4 * 2 - 6)?");
        System.out.println(" Answer: " + (15 + 4 * 2 - 6));   //17
        System.out.println();
    }
}
