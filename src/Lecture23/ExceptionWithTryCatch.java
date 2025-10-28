package Lecture23;

public class ExceptionWithTryCatch {
    public static void main(String[] args) {
        String str = null;
        try {
            System.out.println(str.length());
        } catch (Exception e) {
            e.printStackTrace();
        }
        finally
        {
            System.out.println("This will always execute either try excute or catch execute");
        }
    }
}