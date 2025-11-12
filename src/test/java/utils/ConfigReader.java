package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    // Load properties once during class load
    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            System.out.println("Exception while reading config.properties: " + e.getMessage());
        }
    }

    // Method to fetch property value by key
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}