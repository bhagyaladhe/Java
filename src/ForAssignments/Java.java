package ForAssignments;

public class Java {

        public static void primeCheck(int num) {
            boolean isPrime = false;

            if (num > 1) {
                isPrime = true;
                for (int i = 2; i < num; i++) {
                    if (num % i == 0) {
                        isPrime = false;
                        break;
                    }
                }
            }

            if (isPrime)
                System.out.println(num + " is a prime number.");
            else
                System.out.println(num + " is not a prime number.");
        }

        public static void main(String[] args) {
            primeCheck(9);  // You can test with other values
        }
    }


