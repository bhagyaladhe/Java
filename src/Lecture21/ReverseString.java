package Lecture21;

public class ReverseString {

    public static void main(String[] args) {
        String s = "Madam";
        String rev = "";

        for(int i=s.length()-1; i>=0; i--){
                 rev = rev + s.charAt(i);
        }

        boolean isPalindrome = s.equalsIgnoreCase(rev);

        if(isPalindrome){
            System.out.println("String is palindrome");
        }else {
        System.out.println("String is not palindrome");

    }
    }
}
