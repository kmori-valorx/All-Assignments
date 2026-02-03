package com.assignment1.config;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties"))
        {
            if (input == null) {
                throw new RuntimeException("config.properties not found");
            }
            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Unable to load config.properties", e);
        }
    }

    private ConfigManager() {
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }

    public static String getAppUrl() {
        return get("app.url");
    }

    public static String getEmail() {
        return get("user.email");
    }

    public static String getPassword() {
        return get("user.password");
    }

    public static String getBrowser() {
        return get("default.browser");
    }
}
