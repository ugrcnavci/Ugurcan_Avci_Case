package ui.config;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop;

    public static Properties getProperties() {
        if (prop == null) {
            prop = new Properties();
            try {
                FileInputStream file = new FileInputStream("src/test/resources/config.properties");
                prop.load(file);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return prop;
    }

    public static String get(String key) {
        return getProperties().getProperty(key);
    }
}