package Lecture2;

public class LogicalOperator {
    public static void main(String[] args) {
        logicalOperators();
    }

    static void logicalOperators() {
        boolean x = true, y = false;
        System.out.println("=== Logical Operators ===");
        System.out.println("x && y: " + (x && y));      //false
        System.out.println("x || y: " + (x || y));      //true
        System.out.println("!x: " + (!x));              //false
        System.out.println("\n🔹 Challenge: What is the result of !(true || false)?");
        System.out.println("🔸 Answer: " + (!(true || false)));      //false
        System.out.println();
    }
}
