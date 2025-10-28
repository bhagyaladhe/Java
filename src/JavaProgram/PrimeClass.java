package JavaProgram;

public class PrimeClass {
    public static void main(String[] args) {
        int x= 12;
        boolean isPrime = true;

        for(int i=2; i<x-1; i++){
            if(x%i==0){
                isPrime = false;
                break;
            }
        }
        if(isPrime){
            System.out.println(x+ " is a prime number.");
        }
        else{
                System.out.println(x+ " is not a prime number.");
        }
    }
}
