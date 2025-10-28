package Lecture17Assignment;

public class UseOfString {
    public static void main(String[] args) {

        //Declaration of the string with literals
        //Compare the memory location
        String s= "Bhagyashri";
        String s1= "Bhagyashri";

        //s and s1 point to the same memory location so s==s1 is true
        System.out.println(s==s1);

        //Declaration of the string with new keyword
        //Compare the memory location
        String s2= new String("Student");
        String s3 = new String("Student");

        //s and s1 point to the different memory location so s2==s3 is false
        System.out.println(s2==s3);

       //Compare the data or the content
        //Both will be true as they are comparing the data
        System.out.println(s1.equals(s));
        System.out.println(s2.equals(s3));

        //Data is different so it is false
        String s4= new String("Student");
        String s5 = new String("Students");
        System.out.println(s4.equals(s5));
    }
}
