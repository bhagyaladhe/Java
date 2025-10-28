package Lecture24;

import java.io.File;
import java.sql.SQLOutput;

public class FileHandle {
    public static void main(String[] args) {
        File file = new File("C:\\Users\\Dell\\Desktop\\STAD\\Software\\Java installer\\test.txt");
    try
    {
        if(file.createNewFile())
        {
            System.out.println("File created :"+file.getName());
        }else
        {
            System.out.println("File is already exist");
        }

        System.out.println("File path: "+file.getAbsolutePath());
        System.out.println("File can be read or not: "+file.canRead());
        System.out.println("File can be read or not: "+file.canWrite());
        System.out.println("File can be read or not: "+file.length());
        System.out.println("File can be read or not: "+file.exists());

    }
    catch(Exception e)
    {
        e.printStackTrace();
    }



    }
}
