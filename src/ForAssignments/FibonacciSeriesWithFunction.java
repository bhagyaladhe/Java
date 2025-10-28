package ForAssignments;

public class FibonacciSeriesWithFunction {

       public static void printFibonacci(int num) {
            int a = 0;
            int b = 1;
            System.out.print(a + " " + b + " ");

            for (int i = 2; i < num; i++) {
                int c = a + b;
                System.out.print(c + " ");
                a = b;
                b = c;
            }
        }

        public static void main(String[] args) {
            int n = 10;
            printFibonacci(n);
        }
    }


