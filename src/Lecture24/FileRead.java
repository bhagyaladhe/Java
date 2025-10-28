package Lecture24;

import java.io.FileReader;

public class FileRead {
    public static void main(String[] args) {
        try
        {
            FileReader file = new FileReader("C:\\Users\\Dell\\Desktop\\STAD\\Software\\Java installer\\test.txt");
            int c= 0;
            while((c= file.read())!=-1){
            System.out.println((char) c);
           }

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
