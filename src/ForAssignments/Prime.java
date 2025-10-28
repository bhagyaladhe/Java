package ForAssignments;

public class Prime {
    public static void main(String[] args) {
        int num = 11;                    //We have to check the value assign to num is prime or not
        boolean isPrime = true;          //Here we are considering the num is prime number

        // for Prime number is divisible by itself so Here we have to check til it is not divisible,
        // so it is not divisible till less than num means in for loop we have put i<11 not i<=11.

        for (int i = 2; i < num; i++) {  //Here we are using the for loop to perform iteration and
            if (num % i == 0) {           //Here we are declaring that if remender is zero then number is divisible
                isPrime = false;          //And above condition is false which we have consider that num is prime
                break;                    //Here we have break the for loop after condition is satisfied
            }
        }
        //Here we are printing the statement that number is prime or not on the basis of the which condition is true or false
        if (isPrime)
            System.out.println(num + " is a prime number.");
        else
            System.out.println(num + " is not a prime number.");
    }
}
