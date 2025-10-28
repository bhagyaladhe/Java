package Lecture24;

import java.io.FileInputStream;
import java.util.Properties;
public class ConfigFile {
    public static void main(String[] args) {
        try
        {
            FileInputStream file = new FileInputStream("C:\\Users\\Dell\\IdeaProjects\\Practiceproject\\src\\Lecture24\\config.properties");
            Properties prop = new Properties();
            prop.load(file);

            String url = prop.getProperty("url");
            String apiUrl = prop.getProperty("api.url");

            System.out.println("Url "+url);
            System.out.println("Api url :" + apiUrl);

            file.close();

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
