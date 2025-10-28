package Lecture2;

public class UnaryOperator {
    public static void main(String[] args) {
        unaryOperators();
    }
    static void unaryOperators() {
        int d = 7;
        System.out.println("=== Unary Operators ===");
        System.out.println("Initial d = " + d);  //7
        System.out.println("++d = " + (++d));    //8
        System.out.println("d++ = " + (d++));    //8
        System.out.println("After d++ = " + d);  //9
        System.out.println("--d = " + (--d));    //8
        System.out.println("d-- = " + (d--));    //8
        System.out.println("After d-- = " + d);  //7
        System.out.println("\n🔹 Challenge: What is the final value of d if we start at 5 and do ++d; d--; --d?");
        int x = 5;
        ++x;
        x--;
        --x;
        System.out.println("🔸 Answer: " + x);
        System.out.println();
    }
}
