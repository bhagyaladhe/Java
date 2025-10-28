package Lecture2;

public class RelationalOperator {
    public static void main(String[] args) {
        relationalOperators();

    }

    static void relationalOperators() {
        int a = 10, b = 5;
        System.out.println("=== Relational Operators ===");
        System.out.println("a == b: " + (a == b));     //false
        System.out.println("a != b: " + (a != b));     //true
        System.out.println("a > b: " + (a > b));       //true
        System.out.println("a < b: " + (a < b));       //true
        System.out.println("a >= b: " + (a >= b));     //true
        System.out.println("a <= b: " + (a <= b));     //false
        System.out.println("\n🔹 Challenge: Is (15 >= 10 && 5 < 3) true?");
        System.out.println("🔸 Answer: " + (15 >= 10 && 5 < 3));    //false
        System.out.println();
    }

}
