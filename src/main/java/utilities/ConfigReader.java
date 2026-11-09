package utilities;

import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = PropertiesConfig.load("config/config.properties");

    private ConfigReader() {}

    // Ưu tiên: -Dkey=value (dòng lệnh) > file config
    public static String get(String key) {
        String value = System.getProperty(key, properties.getProperty(key));
        if (value == null) {
            throw new RuntimeException("Missing config key: " + key);
        }
        return value.trim();
    }

    public static String get(String key, String defaultValue) {
        String value = System.getProperty(key, properties.getProperty(key));
        return value == null ? defaultValue : value.trim();
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

//    public static String getUrl()     { return get("url"); }
    public static String getBrowser()   { return get("browser"); }
    public static boolean isHeadless()  { return getBoolean("headless"); }
    public static String getEnvironment() { return get("environment"); }
    public static String getUserUrl()   { return get("user.url"); }
    public static String getUserHttpUrl() {return  get("user.url.http");}
    public static String getAdminUrl()  { return get("admin.url"); }
}