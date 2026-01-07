package com.rl.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private static final Properties properties = new Properties();

    static {
        InputStream rlInputStream = ConfigLoader.class.getClassLoader().getResourceAsStream("config/application.properties");
        InputStream cvlInputStream = ConfigLoader.class.getClassLoader().getResourceAsStream("config/cvlapplication.properties");

        if (rlInputStream != null) {
            try {
                properties.load(rlInputStream);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load configuration", e);
            }
        } else if (cvlInputStream != null) {
            try {
                properties.load(cvlInputStream);
            } catch (IOException e) {
                throw new RuntimeException("Failed to load configuration", e);
            }
        } else {
            throw new RuntimeException("Property file 'application.properties' not found in the classpath");
        }
    }

    public static String getRequiredProperty(String propertyName) {
        String value = properties.getProperty(propertyName);
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Property '" + propertyName + "' is missing from the configuration.");
        }
        return value;
    }

    public static String getRetryCount() {
        return getRequiredProperty("retryCount");
    }

    public static String getEmailId() {
        return getRequiredProperty("candidateEmailAddress");
    }

    public static String getPassword() {
        return getRequiredProperty("candidatePassword");
    }

    public static String getAppiumServerUrl() {
        return getRequiredProperty("appiumServerURL");
    }

    public static String getAppActivity() {
        return getRequiredProperty("appActivity");
    }

    public static String getAppPackage() {
        return getRequiredProperty("appPackage");
    }

    public static String getResumeFilePath(){ return getRequiredProperty("filePath");}
}