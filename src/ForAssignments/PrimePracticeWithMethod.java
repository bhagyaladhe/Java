package ForAssignments;

public class PrimePracticeWithMethod {

    public static void primeCheck(int num)
    {
        boolean isPrime = true;
        for(int i=2; i<num; i++){
            if(num % i == 0){
                isPrime = false;
                break;
            }
        }
        if(isPrime)
            System.out.println(num + " is a prime number.");
        else
            System.out.println(num + " is not a prime number.");


    }
    public static void main(String[] args) {
        primeCheck(9);
    }
}
