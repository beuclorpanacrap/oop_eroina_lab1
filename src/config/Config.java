package config;

import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class Config {

    private final Properties config;

    public Config(Properties config) {
        this.config = config;
    }
    public String get(String key) {
        return config.getProperty(key);
    }
    public String getOr(String key, String defaultValue) {
        return config.getProperty(key, defaultValue);
    }
    public static Config load(String filename) throws IOException {
        Properties properties = new Properties();

        try (FileInputStream file = new FileInputStream(filename)) {
            properties.load(file);
        } return new Config(properties);
    }
    public java.util.Set<String> keys() {
        return config.stringPropertyNames();
    }
}
