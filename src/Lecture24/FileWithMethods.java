package Lecture24;

import java.io.File;
import java.io.IOException;

public class FileWithMethods {
    public static void main(String[] args) {
        try{
            File myFile = new File("C:\\Users\\Dell\\Desktop\\STAD\\Software\\Java installer\\test.txt");
            if(myFile.createNewFile()){
                System.out.println("File created "+myFile.getName());
            }else {
                System.out.println("File already exists.");
            }

            if(myFile.exists()){
                System.out.println("File name "+myFile.getName());
                System.out.println("File absoulute path "+myFile.getAbsolutePath());
                System.out.println("File length "+myFile.length());
                System.out.println("File read "+myFile.canRead());
                System.out.println("File write "+myFile.canWrite());
            }
            else{
                System.out.println("File does not exist.");
            }
        }
        catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}
