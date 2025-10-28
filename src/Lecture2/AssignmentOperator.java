package Lecture2;

public class AssignmentOperator {
    public static void main(String[] args) {
        assignmentOperators();
    }
    static void assignmentOperators() {
        int a = 10, b = 5, c;
        System.out.println("=== Assignment Operators ===");
        c = a;
        System.out.println("c = a: " + c);   //10
        c += b;
        System.out.println("c += b: " + c);  //15
        c -= b;
        System.out.println("c -= b: " + c);  //10
        c *= b;
        System.out.println("c *= b: " + c);  //50
        c /= b;
        System.out.println("c /= b: " + c);  //10
        c %= b;
        System.out.println("c %= b: " + c);   //0
        System.out.println("\n🔹 Challenge: If d = 8; what is d *= 3?");
        int d = 8;
        d *= 3;
        System.out.println("🔸 Answer: " + d);   //24
        System.out.println();
    }
}
