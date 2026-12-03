package config;

import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class Config {

    private final Properties config;
    private final List<String> stationKeys = new ArrayList<>();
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
        }
        Config result = new Config(properties);

        for (String line : Files.readAllLines(Path.of(filename))) {
            line = line.trim();

            if (line.startsWith("station.") && line.contains("=")) {
                String key = line.substring(0, line.indexOf('=')).trim();
                result.stationKeys.add(key);
            }
        }
        return result;
    }
    public java.util.Set<String> keys() {
        return config.stringPropertyNames();
    }
    public List <String> getStationKeys() {
        return stationKeys;
    }
    public int getPositiveInt(String key, int defaultValue) {
        int value;

        try {
            value = Integer.parseInt(getOr(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            throw new ConfigException("Invalid number for " + key, e);
        }

        if (value <= 0) {
            throw new ConfigException(key + " must be positive");
        }

        return value;
    }
}
