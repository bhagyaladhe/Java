package Lecture23;
public class ThrowKeyword {
    public static void check(){
        int [] arr = {2,3,5};
        if(arr[5]==7)
        {
            throw new ArrayIndexOutOfBoundsException();
        }
        else
        {
            System.out.println("ar[5]==7");
        }
    }
    public static void main(String[] args) {
        try
        {
            check();
        }
        catch (ArrayIndexOutOfBoundsException e)
        {
            e.printStackTrace();
        }

    }
}
