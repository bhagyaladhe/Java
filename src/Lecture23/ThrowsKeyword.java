package Lecture23;
import java.io.FileReader;
import java.io.IOException;

public class ThrowsKeyword {
    public static void readFile() throws IOException {
        FileReader file = new FileReader("bhagya.xlx");
    }
    public static void main(String[] args) {
        try {
            readFile();
        } catch (IOException e) {
            e.printStackTrace();        }
    }
}
