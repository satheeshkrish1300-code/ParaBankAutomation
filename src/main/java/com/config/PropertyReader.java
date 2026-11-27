package com.config;

import com.utils.LoggerUtils;

import java.io.InputStream;
import java.util.Properties;

public class PropertyReader {

    private static final Properties properties = new Properties();
    private static final String DEFAULT_CONFIG_FILE = "TestData/config.properties";

    static {
        loadProperties(DEFAULT_CONFIG_FILE);
    }

    private PropertyReader() {
        // Prevent instantiation
    }

    public static void loadProperties(String filePath) {
        try (InputStream inputStream = PropertyReader.class.getClassLoader().getResourceAsStream(filePath)) {
            if (inputStream == null) {
                LoggerUtils.error("Property file not found in classpath: " + filePath);
                throw new RuntimeException("Property file not found: " + filePath);
            }
            properties.load(inputStream);
            LoggerUtils.info("Loaded properties from: " + filePath);
        } catch (Exception e) {
            LoggerUtils.error("Failed to load properties file: " + filePath, e);
            throw new RuntimeException("Failed to load properties file: " + filePath, e);
        }
    }

    public static void setProperty(String key, String value) {
        properties.setProperty(key, value);
    }

    public static String getProperty(String key) {
        String systemProp = System.getProperty(key);
        if (systemProp != null) {
            return systemProp;
        }
        String value = properties.getProperty(key);
        if (value == null) {
            LoggerUtils.error("Property key not found: " + key);
            throw new RuntimeException("Property key not found: " + key);
        }
        return value.trim();
    }

    public static String getProperty(String key, String defaultValue) {
        String systemProp = System.getProperty(key);
        if (systemProp != null) {
            return systemProp;
        }
        String value = properties.getProperty(key);
        return (value != null) ? value.trim() : defaultValue;
    }

    public static int getIntProperty(String key) {
        return Integer.parseInt(getProperty(key));
    }

    public static boolean getBooleanProperty(String key) {
        return Boolean.parseBoolean(getProperty(key));
    }
}