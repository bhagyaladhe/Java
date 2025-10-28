package Lecture2;

public class BitwiseOperator {
    public static void main(String[] args) {
        bitwiseOperators();
    }
    static void bitwiseOperators() {
        int a = 10, b = 5;
        System.out.println("=== Bitwise Operators ===");
        System.out.println("a & b = " + (a & b));
        System.out.println("a | b = " + (a | b));
        System.out.println("a ^ b = " + (a ^ b));
        System.out.println("~a = " + (~a));
        System.out.println("a << 1 = " + (a << 1));
        System.out.println("a >> 1 = " + (a >> 1));
        System.out.println("\n🔹 Challenge: What is the result of 6 & 3?");
        System.out.println("🔸 Answer: " + (6 & 3));
        System.out.println();
    }
}
