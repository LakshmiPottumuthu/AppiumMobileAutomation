
package com.rl.base;

import com.rl.utils.ConfigLoader;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.IOException;
import java.net.URL;

public class BaseTest {
    protected ThreadLocal<AppiumDriver> driver = new ThreadLocal<>();
    String platformName = System.getProperty("platform", "rl");
    String configName = System.getProperty("configName", "androidLocal");
    //String configName = System.getProperty("configName", "iosLocal");
    // Load JSON file
    ObjectMapper objectMapper = new ObjectMapper();
    JsonNode jsonNode;

    {
        try {
            File file = new File("src/test/resources/capabilities.json");
            if (!file.exists()) {
                throw new RuntimeException("JSON file not found at " + file.getAbsolutePath());
            }
            jsonNode = objectMapper.readTree(file);
        } catch (IOException e) {
            throw new RuntimeException("Error loading JSON file: " + e.getMessage(), e);
        }
    }

    @BeforeClass
    public void setUp() throws IOException {
        if (jsonNode == null) {
            throw new RuntimeException("capabilities.json not loaded.");
        }
        JsonNode platformCapabilities = jsonNode.get(configName);

        if (platformCapabilities == null) {
            throw new RuntimeException("Invalid config name: " + configName + ". Available keys: " + jsonNode.fieldNames());
        }
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", platformCapabilities.get("platformName").asText());
        capabilities.setCapability("deviceName", platformCapabilities.get("deviceName").asText());
        //capabilities.setCapability("platformVersion", platformCapabilities.get("platformVersion").asText());
        String platform = platformCapabilities.get("platformName").asText();
        capabilities.setCapability("automationName",
                platform.equalsIgnoreCase("iOS") ? "XCUITest" : "UiAutomator2");
        capabilities.setCapability("app", System.getProperty("user.dir") + "/src/main/resources/output/app.apk");
       // capabilities.setCapability("app",  System.getProperty("user.dir") + "/src/main/resources/output/ResumeLibraryStaging.app");
        //capabilities.setCapability("udid", platformCapabilities.get("udid").asText());
        //capabilities.setCapability("disableIdLocatorAutocompletion", true);
        // Initialize the driver based on the platform
        driver.set(initializeDriver(platform, capabilities));
    }

    private AppiumDriver initializeDriver(String platform, DesiredCapabilities capabilities) throws IOException {
        String lambdaURL = "https://YOUR_USERNAME:YOUR_ACCESS_KEY@mobile-hub.lambdatest.com/wd/hub";

        if (configName.contains("Lambda")) {
            return platform.equalsIgnoreCase("Android") ?
                    new AndroidDriver(new URL(lambdaURL), capabilities) :
                    new IOSDriver(new URL(lambdaURL), capabilities);
        } else {
            return platform.equalsIgnoreCase("Android") ?
                    new AndroidDriver(new URL(ConfigLoader.getAppiumServerUrl()), capabilities) :
                    new IOSDriver(new URL(ConfigLoader.getAppiumServerUrl()), capabilities);
        }
    }

    public AppiumDriver getDriver() {
        if (driver == null) {
            throw new IllegalArgumentException("Driver can't be null");
        }
        return driver.get();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.get().quit();
            driver.remove();
        }
    }

}
