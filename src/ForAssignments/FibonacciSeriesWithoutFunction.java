package ForAssignments;

public class FibonacciSeriesWithoutFunction {

        public static void main(String[] args) {
            //Here we are giving value to n, for which value we need fibonacci series
            int n = 10;

            // As we know, we have to add the first two numbers then we will get third number in fibonacci series
            // so here we are assigning values as 1 and 0 which remains same.
            int a = 0;
            int b = 1;

            //Here we are printing those numbers
            System.out.print(a + " " + b + " ");

            //For loop for performing the iteration till n, here we have given 2 value to i, as we know 0 and 1 remains same after it will perform 8 iterations
            for (int i = 2; i < n; i++) {
                int c = a + b;
                System.out.print(c + " ");
                a = b;
                b = c;
            }
        }
    }


