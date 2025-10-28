package ForAssignments;

public class OddNumberusingForloop {
    public static void oddMethod(int odd) {
        for (int i = 1; i <= odd; i = i + 2) {
            System.out.println("Odd number: " + i);
        }
    }
        public static void main(String str []){
            int limit = 20;
            oddMethod(limit);
        }

    }

