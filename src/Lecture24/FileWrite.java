package Lecture24;

import java.io.FileWriter;

public class FileWrite {

    public static void main(String[] args) {

        try
        {
            FileWriter file = new FileWriter("C:\\Users\\Dell\\Desktop\\STAD\\Software\\Java installer\\test.txt");
            file.write("This is file writer");
            file.close();
            System.out.println("Written text successfully");
        }
        catch (Exception e)
        {
        e.printStackTrace();
        }
    }
}
