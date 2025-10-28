package JavaProgram;

public class Prime {
    public static void main(String[] args) {
        int x = 12;
        int count = 0;

        for(int i=2; i<x-1; i++){
            if(x%i==0){
                count =1;
                break;
            }
        }
        if(count==0){
            System.out.println(x+ " is a prime number");
        }
        else{
            System.out.println(x+ " is not a prime number");
        }
    }

}
