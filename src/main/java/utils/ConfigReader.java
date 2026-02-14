package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private Properties properties;
    private FileInputStream fis;

    public ConfigReader() {
        try {
            properties = new Properties();
            fis = new FileInputStream("src/main/java/data.properties");
            properties.load(fis);
        } catch (IOException e) {
            System.out.println("Error loading data.properties file");
            e.printStackTrace();
        }
    }
    public String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property not found: " + key);
        }
        return value;
    }
    public String getBrowser() {
        return getProperty("browser");
    }
    public String getBaseUrl() {
        return getProperty("URL");
    }
}