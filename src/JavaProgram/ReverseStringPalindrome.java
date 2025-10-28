package JavaProgram;

public class ReverseStringPalindrome {
    public static void main(String[] args) {
        String original = "Bhagyashri";
        String reversed = "";
        for(int i=original.length()-1; i>=0;i--){
            reversed = reversed + original.charAt(i);
        }

        System.out.println("Print original string "+original);
        System.out.println("Print reversed string "+reversed);

        if(original.equals(reversed)){
            System.out.println(original+" is a palindrome");
        }else{
            System.out.println(original+" is not a palindrome");
        }
    }
}
