package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PropertiesConfig {

    private PropertiesConfig() {}

    // Nạp 1 file .properties trong classpath
    public static Properties load(String fileName) {
        Properties properties = new Properties();
        try (InputStream input = PropertiesConfig.class.getClassLoader().getResourceAsStream(fileName)) {
            if (input == null) {
                throw new RuntimeException("Cannot find " + fileName + " in classpath");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Cannot load " + fileName, e);
        }
        return properties;
    }
}
