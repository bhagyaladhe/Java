package Lecture23;

public class MultipleExceptionCatches {
    public static void main(String[] args) {
        try
        {
            int num =10/0;
            String str = null;
            int [] arr = {3,7,2,5};
            System.out.println(str.length());
            System.out.println(arr[7]);

        }
        catch (ArithmeticException e){
            e.printStackTrace();

        }
        catch (NullPointerException e){
           System.out.println("NullPointerException caught: "+e.getMessage());
        }
        catch (ArrayIndexOutOfBoundsException e){
            e.printStackTrace();
        }
    }
}
